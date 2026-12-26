package com.global.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.global.Entity.Products;
import com.global.Global.GlobalCart;
import com.global.Service.ProductServes;

@Controller
public class CartController {

	@Autowired
	private ProductServes productServes;
	@Autowired
	private GlobalCart globalCart;

	@GetMapping("/addToCart/{id}")
	public String CartAdd(@PathVariable Long id) {
		if (productServes.findProduct(id).isPresent()) {
			globalCart.add(id);
		}
		return "redirect:/shop";
	}

	@GetMapping("/cart")
	public String Cart(Model model) {
		List<Products> products = loadCartProducts();
		model.addAttribute("cartCount", products.size());
		model.addAttribute("total", total(products));
		model.addAttribute("cart", products);
		return "Cart";
	}

	@GetMapping("/cart/removeItem/{index}")
	public String deleteItemfromCart(@PathVariable int index) {
		globalCart.remove(index);
		return "redirect:/cart";
	}

	@GetMapping("/checkout")
	public String Checkout(Model model) {
		List<Products> products = loadCartProducts();
		model.addAttribute("total", total(products));
		model.addAttribute("cartCount", products.size());
		return "Checkout";
	}

	/** Loads the cart's products and drops any that were deleted from the shop. */
	private List<Products> loadCartProducts() {
		List<Long> ids = globalCart.getProductIds();
		List<Products> products = new ArrayList<>();
		for (int i = ids.size() - 1; i >= 0; i--) {
			Optional<Products> product = productServes.findProduct(ids.get(i));
			if (product.isPresent()) {
				products.add(0, product.get());
			} else {
				globalCart.remove(i);
			}
		}
		return products;
	}

	private double total(List<Products> products) {
		return products.stream().mapToDouble(Products::getPrice).sum();
	}
}
