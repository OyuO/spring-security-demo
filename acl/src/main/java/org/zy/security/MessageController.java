package org.zy.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class MessageController {

	private final MessageRepository messages;

	MessageController(MessageRepository messages) {
		this.messages = messages;
	}

	@GetMapping
	@PostFilter("hasPermission(filterObject, read)")
	Iterable<Message> getMessages() {
		return this.messages.findAll();
	}

	@GetMapping("/{id}")
	@PostAuthorize("hasPermission(returnObject, read)")
	ResponseEntity<Message> getMessages(Long id) {
		return this.messages.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

}
