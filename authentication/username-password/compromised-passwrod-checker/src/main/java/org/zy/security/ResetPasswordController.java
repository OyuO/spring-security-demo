
package org.zy.security;

import jakarta.servlet.http.HttpSession;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
class ResetPasswordController {

	private final InMemoryUserDetailsManager userDetailsManager;

	private final PasswordEncoder passwordEncoder;

	ResetPasswordController(InMemoryUserDetailsManager userDetailsManager, PasswordEncoder passwordEncoder) {
		this.userDetailsManager = userDetailsManager;
		this.passwordEncoder = passwordEncoder;
	}

	@PostMapping("/reset-password")
	String resetPassword(ResetPasswordRequest resetPasswordRequest, HttpSession session) {
		String newPassword = this.passwordEncoder.encode(resetPasswordRequest.newPassword());
		this.userDetailsManager.changePassword(resetPasswordRequest.currentPassword(), newPassword);
		session.removeAttribute("compromised_password");
		return "redirect:/";
	}

	record ResetPasswordRequest(String currentPassword, String newPassword) {
	}

}
