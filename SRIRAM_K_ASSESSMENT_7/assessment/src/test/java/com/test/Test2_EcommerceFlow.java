package com.test;

import org.testng.annotations.Test;

import com.pages.CartPage;
import com.pages.ProductPage;
import com.pages.WishlistPage;

public class Test2_EcommerceFlow extends BaseTest

{
	
	ProductPage product;
    WishlistPage wishlist;
    CartPage cart;
    
    @Test(priority = 1)
    public void searchProduct() {

        product = new ProductPage(getDriver());
        product.searchProduct("Dress");
    }

    @Test(priority = 2, dependsOnMethods = "searchProduct")
    public void addWishlist() {

        product = new ProductPage(getDriver());
        product.addToWishlist();

        wishlist = new WishlistPage(getDriver());
        wishlist.verifyWishlist();
    }

    

}
