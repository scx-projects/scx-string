package dev.scx.string;

/// ScxString
///
/// @author scx567888
/// @version 0.0.1
public final class ScxString {

    // ********************** IgnoreCase 相关 *************************

    /// startsWith (忽略大小写)
    public static boolean startsWithIgnoreCase(String string, String prefix, int toffset) {
        return string.regionMatches(true, toffset, prefix, 0, prefix.length());
    }

    /// startsWith (忽略大小写)
    public static boolean startsWithIgnoreCase(String string, String prefix) {
        return startsWithIgnoreCase(string, prefix, 0);
    }

    /// endsWith (忽略大小写)
    public static boolean endsWithIgnoreCase(String string, String suffix) {
        return string.regionMatches(true, string.length() - suffix.length(), suffix, 0, suffix.length());
    }

    /// indexOf (忽略大小写)
    public static int indexOfIgnoreCase(String string, String target) {
        var stringLength = string.length();

        return indexOfIgnoreCase0(string, target, 0, stringLength);
    }

    /// indexOf (忽略大小写)
    public static int indexOfIgnoreCase(String string, String target, int fromIndex) {
        var stringLength = string.length();

        if (fromIndex < 0) {
            fromIndex = 0;
        }

        if (fromIndex > stringLength) {
            fromIndex = stringLength;
        }

        return indexOfIgnoreCase0(string, target, fromIndex, stringLength);
    }

    /// indexOf (忽略大小写)
    public static int indexOfIgnoreCase(String string, String target, int beginIndex, int endIndex) {
        var stringLength = string.length();

        if (beginIndex < 0 || beginIndex > endIndex || endIndex > stringLength) {
            throw new StringIndexOutOfBoundsException(
                "Range [" + beginIndex + ", " + endIndex + ") out of bounds for length " + stringLength
            );
        }

        return indexOfIgnoreCase0(string, target, beginIndex, endIndex);
    }

    /// indexOf (忽略大小写, 内部方法)
    private static int indexOfIgnoreCase0(String string, String target, int beginIndex, int endIndex) {
        var targetLength = target.length();

        if (targetLength == 0) {
            return beginIndex;
        }

        var max = endIndex - targetLength;

        for (var i = beginIndex; i <= max; i = i + 1) {
            if (string.regionMatches(true, i, target, 0, targetLength)) {
                return i;
            }
        }

        return -1;
    }

    /// lastIndexOf (忽略大小写)
    public static int lastIndexOfIgnoreCase(String string, String target) {
        var stringLength = string.length();

        return lastIndexOfIgnoreCase0(string, target, 0, stringLength);
    }

    /// lastIndexOf (忽略大小写)
    public static int lastIndexOfIgnoreCase(String string, String target, int fromIndex) {
        var stringLength = string.length();
        var targetLength = target.length();

        if (fromIndex < 0) {
            return -1;
        }

        var max = stringLength - targetLength;

        if (fromIndex > max) {
            fromIndex = max;
        }

        return lastIndexOfIgnoreCase0(string, target, 0, fromIndex + targetLength);
    }

    /// lastIndexOf (忽略大小写, 内部方法)
    private static int lastIndexOfIgnoreCase0(String string, String target, int beginIndex, int endIndex) {
        var targetLength = target.length();

        if (targetLength == 0) {
            return endIndex;
        }

        var max = endIndex - targetLength;

        for (var i = max; i >= beginIndex; i = i - 1) {
            if (string.regionMatches(true, i, target, 0, targetLength)) {
                return i;
            }
        }

        return -1;
    }

    /// contains (忽略大小写)
    public static boolean containsIgnoreCase(String string, String target) {
        return indexOfIgnoreCase(string, target) >= 0;
    }

    // ********************** CodePoint 相关 *************************

    /// split (根据 CodePoint)
    public static String[] splitByCodePoint(String string) {
        var codePoints = string.codePoints().toArray();
        var value = new String[codePoints.length];
        for (var i = 0; i < codePoints.length; i = i + 1) {
            value[i] = Character.toString(codePoints[i]);
        }
        return value;
    }

    /// length (根据 CodePoint)
    public static int lengthByCodePoint(String string) {
        return string.codePointCount(0, string.length());
    }

    /// charAt (根据 CodePoint)
    /// 这里的 char 泛指 朴素概念上的一个字符, 所以返回 String.
    public static String charAtByCodePoint(String string, int index) {
        var realIndex = string.offsetByCodePoints(0, index);
        var codePoint = string.codePointAt(realIndex);

        return Character.toString(codePoint);
    }

    /// substring (根据 CodePoint)
    public static String substringByCodePoint(String string, int beginIndex) {
        var realBeginIndex = string.offsetByCodePoints(0, beginIndex);

        return string.substring(realBeginIndex);
    }

    /// substring (根据 CodePoint)
    public static String substringByCodePoint(String string, int beginIndex, int endIndex) {
        var realBeginIndex = string.offsetByCodePoints(0, beginIndex);
        var realEndIndex = string.offsetByCodePoints(realBeginIndex, endIndex - beginIndex);

        return string.substring(realBeginIndex, realEndIndex);
    }

}
