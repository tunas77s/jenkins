package com.spring.app.service;

import java.util.List;
import java.util.Map;

import com.spring.app.domain.RecipeDto;

public interface RecipeService {
	public RecipeDto findById(String rcp_seq);
	public List<Map<String, Object>> recommendRecipes(List<String> ingredients);
	public List<Map<String, Object>> recommendRecipes(String keyword);
}
