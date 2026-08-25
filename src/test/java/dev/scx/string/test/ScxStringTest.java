package dev.scx.string.test;

import dev.scx.string.ScxString;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ScxStringTest {

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
        test9();
        test10();
    }

    /// startsWithIgnoreCase
    @Test
    public static void test1() {
        assertTrue(ScxString.startsWithIgnoreCase("aBc123", "ABC"));
        assertTrue(ScxString.startsWithIgnoreCase("abc123", ""));
        assertTrue(ScxString.startsWithIgnoreCase("xxxAbC123", "abc", 3));

        assertFalse(ScxString.startsWithIgnoreCase("aBc123", "7777"));
        assertFalse(ScxString.startsWithIgnoreCase("abc", "abcd"));
        assertFalse(ScxString.startsWithIgnoreCase("xxxAbC123", "abc", 2));
        assertFalse(ScxString.startsWithIgnoreCase("abc", "a", -1));

        assertThrows(NullPointerException.class, () -> ScxString.startsWithIgnoreCase(null, "abc"));
        assertThrows(NullPointerException.class, () -> ScxString.startsWithIgnoreCase("abc", null));
        assertThrows(NullPointerException.class, () -> ScxString.startsWithIgnoreCase(null, "abc", 0));
        assertThrows(NullPointerException.class, () -> ScxString.startsWithIgnoreCase("abc", null, 0));
    }

    /// endsWithIgnoreCase
    @Test
    public static void test2() {
        assertTrue(ScxString.endsWithIgnoreCase("123aBc", "ABC"));
        assertTrue(ScxString.endsWithIgnoreCase("abc123", ""));
        assertTrue(ScxString.endsWithIgnoreCase("abc", "ABC"));

        assertFalse(ScxString.endsWithIgnoreCase("123aBc", "7777"));
        assertFalse(ScxString.endsWithIgnoreCase("abc", "zabc"));
        assertFalse(ScxString.endsWithIgnoreCase("abc", "ab"));

        assertThrows(NullPointerException.class, () -> ScxString.endsWithIgnoreCase(null, "abc"));
        assertThrows(NullPointerException.class, () -> ScxString.endsWithIgnoreCase("abc", null));
    }

    /// indexOfIgnoreCase(String, String)
    @Test
    public static void test3() {
        assertEquals(ScxString.indexOfIgnoreCase("aBcABCabc", "abc"), 0);
        assertEquals(ScxString.indexOfIgnoreCase("xxAbCxx", "abc"), 2);
        assertEquals(ScxString.indexOfIgnoreCase("xxAbCxx", "ABC"), 2);

        assertEquals(ScxString.indexOfIgnoreCase("abc", ""), 0);
        assertEquals(ScxString.indexOfIgnoreCase("abc", "d"), -1);
        assertEquals(ScxString.indexOfIgnoreCase("abc", "abcd"), -1);

        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase(null, "abc"));
        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase("abc", null));
    }

    /// indexOfIgnoreCase(String, String, int)
    @Test
    public static void test4() {
        var s = "abcABCabc";

        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 0), 0);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 1), 3);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 4), 6);

        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", -99), 0);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 99), -1);

        assertEquals(ScxString.indexOfIgnoreCase(s, "", -99), 0);
        assertEquals(ScxString.indexOfIgnoreCase(s, "", 2), 2);
        assertEquals(ScxString.indexOfIgnoreCase(s, "", 99), s.length());

        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase(null, "abc", 0));
        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase(s, null, 0));
        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase(s, null, 99));
    }

    /// indexOfIgnoreCase(String, String, int, int)
    @Test
    public static void test5() {
        var s = "xxAbCxxABCxx";

        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 0, s.length()), 2);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 3, s.length()), 7);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 0, 5), 2);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 0, 4), -1);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", 3, 7), -1);

        assertEquals(ScxString.indexOfIgnoreCase(s, "", 4, 4), 4);
        assertEquals(ScxString.indexOfIgnoreCase(s, "", 4, 8), 4);
        assertEquals(ScxString.indexOfIgnoreCase(s, "abc", s.length(), s.length()), -1);
        assertEquals(ScxString.indexOfIgnoreCase(s, "", s.length(), s.length()), s.length());

        assertThrows(StringIndexOutOfBoundsException.class, () -> ScxString.indexOfIgnoreCase(s, "abc", -1, 2));
        assertThrows(StringIndexOutOfBoundsException.class, () -> ScxString.indexOfIgnoreCase(s, "abc", 3, 2));
        assertThrows(StringIndexOutOfBoundsException.class, () -> ScxString.indexOfIgnoreCase(s, "abc", 0, s.length() + 1));
        assertThrows(StringIndexOutOfBoundsException.class, () -> ScxString.indexOfIgnoreCase(s, "abc", s.length() + 1, s.length() + 1));
        assertThrows(StringIndexOutOfBoundsException.class, () -> ScxString.indexOfIgnoreCase(s, "abc", 1, s.length() + 1));

        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase(null, "abc", 0, 1));
        assertThrows(NullPointerException.class, () -> ScxString.indexOfIgnoreCase(s, null, 0, s.length()));
    }

    /// lastIndexOfIgnoreCase(String, String)
    @Test
    public static void test6() {
        var s = "abcABCabc";

        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "abc"), 6);
        assertEquals(ScxString.lastIndexOfIgnoreCase("ABCABC", "abc"), 3);

        assertEquals(ScxString.lastIndexOfIgnoreCase("abc", ""), 3);
        assertEquals(ScxString.lastIndexOfIgnoreCase("abc", "d"), -1);
        assertEquals(ScxString.lastIndexOfIgnoreCase("abc", "abcd"), -1);

        assertThrows(NullPointerException.class, () -> ScxString.lastIndexOfIgnoreCase(null, "abc"));
        assertThrows(NullPointerException.class, () -> ScxString.lastIndexOfIgnoreCase("abc", null));
    }

    /// lastIndexOfIgnoreCase(String, String, int)
    @Test
    public static void test7() {
        var s = "abcABCabc";

        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "abc", 99), 6);
        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "abc", 6), 6);
        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "abc", 5), 3);
        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "abc", 2), 0);
        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "abc", -1), -1);

        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "", 99), s.length());
        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "", 1), 1);
        assertEquals(ScxString.lastIndexOfIgnoreCase(s, "", -1), -1);

        assertEquals(ScxString.lastIndexOfIgnoreCase("abc", "abcd", 99), -1);
        assertEquals(ScxString.lastIndexOfIgnoreCase("abc", "abcd", 0), -1);

        assertThrows(NullPointerException.class, () -> ScxString.lastIndexOfIgnoreCase(null, "abc", 0));
        assertThrows(NullPointerException.class, () -> ScxString.lastIndexOfIgnoreCase(s, null, 0));
        assertThrows(NullPointerException.class, () -> ScxString.lastIndexOfIgnoreCase(s, null, 99));
    }

    /// containsIgnoreCase
    @Test
    public static void test8() {
        assertTrue(ScxString.containsIgnoreCase("xxAbCxx", "abc"));
        assertTrue(ScxString.containsIgnoreCase("abc", ""));
        assertTrue(ScxString.containsIgnoreCase("你好ABC", "abc"));

        assertFalse(ScxString.containsIgnoreCase("xxAbCxx", "777"));
        assertFalse(ScxString.containsIgnoreCase("", "abc"));

        assertThrows(NullPointerException.class, () -> ScxString.containsIgnoreCase(null, "abc"));
        assertThrows(NullPointerException.class, () -> ScxString.containsIgnoreCase("abc", null));
    }

    /// splitByCodePoint / lengthByCodePoint / charAtByCodePoint
    @Test
    public static void test9() {
        var correctResults = new String[]{"🐷", "😂", "🤣", "😅", "😍", "😡", "1", "2", "3", "你", "好"};
        var finalResult = ScxString.splitByCodePoint("🐷😂🤣😅😍😡123你好");
        assertEquals(finalResult, correctResults);

        assertEquals(ScxString.splitByCodePoint("a😀b"), new String[]{"a", "😀", "b"});
        assertEquals(ScxString.splitByCodePoint(""), new String[]{});

        assertEquals(ScxString.lengthByCodePoint(""), 0);
        assertEquals(ScxString.lengthByCodePoint("abc"), 3);
        assertEquals(ScxString.lengthByCodePoint("a😀b"), 3);
        assertEquals(ScxString.lengthByCodePoint("🐷😂🤣😅😍😡123你好"), 11);

        var s = "a😀b你";

        assertEquals(ScxString.charAtByCodePoint(s, 0), "a");
        assertEquals(ScxString.charAtByCodePoint(s, 1), "😀");
        assertEquals(ScxString.charAtByCodePoint(s, 2), "b");
        assertEquals(ScxString.charAtByCodePoint(s, 3), "你");

        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.charAtByCodePoint(s, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.charAtByCodePoint(s, 4));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.charAtByCodePoint("", 0));

        assertThrows(NullPointerException.class, () -> ScxString.splitByCodePoint(null));
        assertThrows(NullPointerException.class, () -> ScxString.lengthByCodePoint(null));
        assertThrows(NullPointerException.class, () -> ScxString.charAtByCodePoint(null, 0));
    }

    /// substringByCodePoint
    @Test
    public static void test10() {
        var s = "a😀b你c";

        assertEquals(ScxString.substringByCodePoint(s, 0), "a😀b你c");
        assertEquals(ScxString.substringByCodePoint(s, 1), "😀b你c");
        assertEquals(ScxString.substringByCodePoint(s, 3), "你c");
        assertEquals(ScxString.substringByCodePoint(s, 5), "");

        assertEquals(ScxString.substringByCodePoint(s, 0, 2), "a😀");
        assertEquals(ScxString.substringByCodePoint(s, 1, 3), "😀b");
        assertEquals(ScxString.substringByCodePoint(s, 3, 5), "你c");
        assertEquals(ScxString.substringByCodePoint(s, 2, 2), "");

        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, 6));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, 3, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, 0, 6));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, -1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, 0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> ScxString.substringByCodePoint(s, 6, 6));

        assertThrows(NullPointerException.class, () -> ScxString.substringByCodePoint(null, 0));
        assertThrows(NullPointerException.class, () -> ScxString.substringByCodePoint(null, 0, 1));
    }

}
