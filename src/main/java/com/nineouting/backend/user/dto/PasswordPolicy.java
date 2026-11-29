package com.nineouting.backend.user.dto;

/**
 * 비밀번호 규칙 (docs/services/user-service.md): 8~64자, 영문과 숫자를 각각 1자 이상.
 * 특수문자도 쓸 수 있다 (2026-11-29 사용자 결정, 그전에는 영문과 숫자만). 공백과 한글은 안 된다 (눈에 보이는 ASCII 글자만).
 * 64자 상한은 BCrypt가 72바이트까지만 처리하기 때문이다 (ASCII라 한 글자 1바이트). 가입·변경·재설정에 같은 규칙을 쓴다.
 */
public final class PasswordPolicy {

    public static final String REGEX = "^(?=.*[A-Za-z])(?=.*\\d)[!-~]{8,64}$";
    public static final String MESSAGE = "비밀번호는 8~64자로, 영문과 숫자를 각각 1자 이상 포함해야 합니다. 공백과 한글은 쓸 수 없습니다";

    private PasswordPolicy() {
    }
}
