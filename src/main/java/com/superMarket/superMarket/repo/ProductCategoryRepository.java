package com.superMarket.superMarket.repo;

import com.superMarket.superMarket.model.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory,Long> {
}
