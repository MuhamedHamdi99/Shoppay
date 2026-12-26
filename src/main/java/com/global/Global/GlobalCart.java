package com.global.Global;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

/** Shopping cart kept in the HTTP session, so every user has a separate one. */
@Component
@SessionScope
public class GlobalCart implements Serializable {

	private static final long serialVersionUID = 1L;

	private final List<Long> productIds = new ArrayList<>();

	public void add(Long productId) {
		productIds.add(productId);
	}

	public void remove(int index) {
		if (index >= 0 && index < productIds.size()) {
			productIds.remove(index);
		}
	}

	public int size() {
		return productIds.size();
	}

	public List<Long> getProductIds() {
		return new ArrayList<>(productIds);
	}
}
