package com.yog.eureka.discoveryclient.springcloudcartservicediscoveryclient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart")
@RefreshScope
public class CartRestController {

    @Value("${my.yog}")
    //even though its not in our app.prop still it will
    // print cz here we are using config server and this key is defined on config server
    private String yog;

    @Value("${my.dis}")
    //even though its not in our app.prop still it will
    // print cz here we are using config server and this key is defined on config server
    private String dis;

    @GetMapping("/info")
    public ResponseEntity<String> showMessage() {
        return ResponseEntity.ok("WELCOME TO CART SERVICE: FROM CONFIG SERVER: " + yog + dis);
    }
}
