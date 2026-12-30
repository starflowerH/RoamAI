package com.starflowerh.roamai.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Covers every {@link Result} factory overload, including the
 * {@code success(String)} message-only variant that is easy to confuse
 * with {@code success(T)} when the payload itself is a string.
 */
class ResultTest {

    @Test
    void successWithDataUsesDefaultMessage() {
        Result<Integer> result = Result.success(42);

        assertEquals(200, result.getCode());
        assertEquals("success", result.getMessage());
        assertEquals(42, result.getData());
    }

    @Test
    void successWithStringIsMessageOnly() {
        Result<Object> result = Result.success("created");

        assertEquals(200, result.getCode());
        assertEquals("created", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void successWithMessageAndDataKeepsBoth() {
        Result<String> result = Result.success("created", "payload");

        assertEquals(200, result.getCode());
        assertEquals("created", result.getMessage());
        assertEquals("payload", result.getData());
    }

    @Test
    void successAllowsNullData() {
        // Cast forces the data overload; a bare null would bind to success(String).
        Result<Object> result = Result.success((Object) null);

        assertEquals(200, result.getCode());
        assertEquals("success", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void errorWithCodeAndMessageHasNoData() {
        Result<Object> result = Result.error(404, "not found");

        assertEquals(404, result.getCode());
        assertEquals("not found", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void errorWithDataKeepsPayload() {
        Result<String> result = Result.error(400, "invalid", "field=email");

        assertEquals(400, result.getCode());
        assertEquals("invalid", result.getMessage());
        assertEquals("field=email", result.getData());
    }

    @Test
    void errorWithMessageOnlyDefaultsTo500() {
        Result<Object> result = Result.error("boom");

        assertEquals(500, result.getCode());
        assertEquals("boom", result.getMessage());
        assertNull(result.getData());
    }
}
