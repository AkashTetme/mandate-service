package com.bfsi.mandate_service.repository;

import com.bfsi.mandate_service.dto.MandateRequest;
import com.bfsi.mandate_service.dto.MandateResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class DatabaseRepository {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String checkConnection() {
        return jdbcTemplate.queryForObject("select current_database()", String.class);
    }

    public MandateResponse save(MandateRequest mandateRequest) {

        String mandateId = UUID.randomUUID().toString();

        String sql = """
                insert into public.mandates(mandate_id, customer_id, account_number, amount, frequency, status)
                values (?, ?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql, mandateId, mandateRequest.customerId(), mandateRequest.accountNumber(), mandateRequest.amount(), mandateRequest.frequency(), "PENDING");

        return jdbcTemplate.queryForObject("""
                select mandate_id, customer_id, amount, frequency, status, created_at
                from public.mandates
                where mandate_id = ?
                """,
                (rs, rowNum) -> new MandateResponse(
                        rs.getString("mandate_id"),
                        rs.getString("customer_id"),
                        rs.getBigDecimal("amount"),
                        rs.getString("frequency"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toInstant()
                ),
        mandateId);

    }

    public MandateResponse findById(String mandateId) {

       return jdbcTemplate.query(
                """
                        select mandate_id, customer_id, amount, frequency, status, created_at
                        from public.mandates
                        where mandate_id = ?
                        """,
                (rs, rowNum) -> new MandateResponse(
                        rs.getString("mandate_id"),
                        rs.getString("customer_id"),
                        rs.getBigDecimal("amount"),
                        rs.getString("frequency"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toInstant()
                ),
                mandateId
        ).stream().findFirst().orElse(null);

    }

}
