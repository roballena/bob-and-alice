package com.robby.bobandalice.controller;

import com.robby.bobandalice.core.BobAndAliceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BobAndAliceController {

    private final BobAndAliceService bobAndAliceService;

    @GetMapping("next-number")
    public BigInteger getNthNumber(
        @RequestParam int n
    ) {
        return bobAndAliceService.getNthNumber(n);
    }

    @GetMapping("convert-a")
    public String convertAs(
        @RequestParam String input
    ) {
        return bobAndAliceService.convertAs(input);
    }
}
