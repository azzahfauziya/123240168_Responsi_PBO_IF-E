/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.pbo.responsi;

import com.pbo.responsi.controller.CartController;
import com.pbo.responsi.model.CartRepoMYSQL;
import com.pbo.responsi.model.CartRepository;
import com.pbo.responsi.service.DiscountStrategy;
import com.pbo.responsi.service.DiskonBaru;
import com.pbo.responsi.view.CartView;

/**
 *
 * @author farhannivta
 */
public class Responsi {

    public static void main(String[] args) {
        CartRepository repository = new CartRepoMYSQL();
        DiscountStrategy discountStrategy = new DiskonBaru();

        CartView view = new CartView();
        new CartController(repository, view, discountStrategy);
    }
}
