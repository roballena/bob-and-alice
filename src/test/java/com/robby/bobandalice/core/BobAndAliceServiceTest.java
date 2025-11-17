package com.robby.bobandalice.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BobAndAliceServiceTest {

    private BobAndAliceService service;

    @BeforeEach
    void setUp() {
        service = new BobAndAliceService();
    }

    @Test
    void getNthNumber_shouldGiveNthNumberBaseOnGivenSeries() {
        assertEquals(BigInteger.ONE, service.getNthNumber(1));
        assertEquals(BigInteger.TWO, service.getNthNumber(2));
        assertEquals(BigInteger.valueOf(5), service.getNthNumber(3));
        assertEquals(BigInteger.valueOf(20), service.getNthNumber(4));
        assertEquals(BigInteger.valueOf(25), service.getNthNumber(5));
        assertEquals(BigInteger.valueOf(150), service.getNthNumber(6));
        assertEquals(BigInteger.valueOf(157), service.getNthNumber(7));
        assertEquals(BigInteger.valueOf(1256), service.getNthNumber(8));
    }

    @Test
    void convertAs_shouldConvertGivenString() {
        assertEquals("#bcda$bcde#ba$$cbfa$$$bc#b", service.convertAs("abcdaabcdeabaaacbfaaaabcab"));
        assertEquals("123a$bca$bc#35a$", service.convertAs("123aabcaabca35aa"));

        // null and empty string
        assertEquals("", service.convertAs(""));
        assertNull(service.convertAs(null));

        // single 'a' - should become '#'
        assertEquals("#", service.convertAs("a"));
        assertEquals("b#c", service.convertAs("bac"));
        assertEquals("#b#c#", service.convertAs("abaca"));

        // multiple consecutive 'a's
        assertEquals("a$", service.convertAs("aa"));
        assertEquals("a$$", service.convertAs("aaa"));
        assertEquals("a$$$$", service.convertAs("aaaaa"));

        assertEquals("ba$c", service.convertAs("baac"));
        assertEquals("ba$$c", service.convertAs("baaac"));
        assertEquals("a$$$$$$$$", service.convertAs("aaaaaaaaa"));

        // case insensitivity - uppercase 'A'
        assertEquals("#", service.convertAs("A"));
        assertEquals("A$", service.convertAs("AA"));
        assertEquals("A$$", service.convertAs("AAA"));

        // case insensitivity - mixed case
        assertEquals("A$", service.convertAs("Aa"));
        assertEquals("a$", service.convertAs("aA"));
        assertEquals("A$$", service.convertAs("AaA"));
        assertEquals("#bcdA$bcde#bA$$cbfA$$$bc#b", service.convertAs("AbcdAAbcdeAbAAAcbfAAAAbcAb"));

        // string with no 'a's
        assertEquals("bcdefg", service.convertAs("bcdefg"));
        assertEquals("123456", service.convertAs("123456"));
        assertEquals("XYZ", service.convertAs("XYZ"));

        // alternating single and consecutive 'a's
        assertEquals("#b#ba$", service.convertAs("ababaa"));
        assertEquals("#xa$xx#", service.convertAs("axaaxxa"));

        // numbers and special characters
        assertEquals("123#456", service.convertAs("123a456"));
        assertEquals("1a$2a$$3", service.convertAs("1aa2aaa3"));
        assertEquals("#0#0#0", service.convertAs("a0a0a0"));
        assertEquals("#!@#a$%^", service.convertAs("a!@#aa%^"));
        assertEquals("hello#world", service.convertAs("helloaworld"));
        assertEquals("test@#a$$test", service.convertAs("test@#aaatest"));

        // 'a' at beginning and end
        assertEquals("#test", service.convertAs("atest"));
        assertEquals("test#", service.convertAs("testa"));
        assertEquals("#test#", service.convertAs("atesta"));
        assertEquals("a$test", service.convertAs("aatest"));
        assertEquals("testa$", service.convertAs("testaa"));

        // long string with mixed patterns
        assertEquals(
            "Progr#mming is fun #nd #m#zing! #pples #re #wesome!",
            service.convertAs("Programming is fun and amazing! Apples are awesome!")
        );
    }
}