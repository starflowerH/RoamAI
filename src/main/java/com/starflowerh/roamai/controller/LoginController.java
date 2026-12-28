package com.starflowerh.roamai.controller;

import com.starflowerh.roamai.common.Result;
import com.starflowerh.roamai.dto.LoginDTO;
import com.starflowerh.roamai.dto.LoginResponseVO;
import com.starflowerh.roamai.dto.RegisterDTO;
import com.starflowerh.roamai.dto.ResetPasswordDTO;
import com.starflowerh.roamai.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    /** 发送手机短信验证码  POST /auth/code?phone=xxx */
    @PostMapping("/code")
    public Result<String> sendCode(@RequestParam String phone) {
        return loginService.sendCode(phone);
    }

    /** 发送邮箱验证码  POST /auth/email-code?email=xxx */
    @PostMapping("/email-code")
    public Result<String> sendEmailCode(@RequestParam String email) {
        return loginService.sendEmailCode(email);
    }

    /** 注册：手机号/邮箱 + 密码 + 验证码  POST /auth/register */
    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterDTO dto) {
        return loginService.register(dto);
    }

    /** 登录方式一：账号（手机/邮箱）+ 密码  POST /auth/login/password */
    @PostMapping("/login/password")
    public Result<LoginResponseVO> loginByPassword(@RequestBody LoginDTO dto) {
        return loginService.loginByPassword(dto);
    }

    /** 登录方式二：手机号 + 短信验证码  POST /auth/login/code */
    @PostMapping("/login/code")
    public Result<LoginResponseVO> loginByCode(@RequestBody LoginDTO dto) {
        return loginService.loginByCode(dto);
    }

    /** 登录方式三：邮箱 + 邮件验证码  POST /auth/login/email-code */
    @PostMapping("/login/email-code")
    public Result<LoginResponseVO> loginByEmailCode(@RequestBody LoginDTO dto) {
        return loginService.loginByEmailCode(dto);
    }

    /** 重置密码  POST /auth/reset-password */
    @PostMapping("/reset-password")
    public Result<String> resetPassword(@RequestBody ResetPasswordDTO dto) {
        return loginService.resetPassword(dto);
    }
}
