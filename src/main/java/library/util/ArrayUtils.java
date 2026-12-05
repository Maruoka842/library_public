package library.util;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;
import java.util.function.LongBinaryOperator;
import java.util.function.LongUnaryOperator;
import java.util.function.Predicate;
import java.util.stream.IntStream;

import library.util.seq.Permutation;

public class ArrayUtils {
	
    public static boolean[] concatBooleans(List<boolean[]> list) {
        int total = 0;
        for (boolean[] a : list) total += a.length;
        boolean[] result = new boolean[total];
        int pos = 0;
        for (boolean[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static byte[] concatBytes(List<byte[]> list) {
        int total = 0;
        for (byte[] a : list) total += a.length;
        byte[] result = new byte[total];
        int pos = 0;
        for (byte[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static short[] concatShorts(List<short[]> list) {
        int total = 0;
        for (short[] a : list) total += a.length;
        short[] result = new short[total];
        int pos = 0;
        for (short[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static char[] concatChars(List<char[]> list) {
        int total = 0;
        for (char[] a : list) total += a.length;
        char[] result = new char[total];
        int pos = 0;
        for (char[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static int[] concatInts(List<int[]> list) {
        int total = 0;
        for (int[] a : list) total += a.length;
        int[] result = new int[total];
        int pos = 0;
        for (int[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static long[] concatLongs(List<long[]> list) {
        int total = 0;
        for (long[] a : list) total += a.length;
        long[] result = new long[total];
        int pos = 0;
        for (long[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static float[] concatFloats(List<float[]> list) {
        int total = 0;
        for (float[] a : list) total += a.length;
        float[] result = new float[total];
        int pos = 0;
        for (float[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }

    public static double[] concatDoubles(List<double[]> list) {
        int total = 0;
        for (double[] a : list) total += a.length;
        double[] result = new double[total];
        int pos = 0;
        for (double[] a : list) {
            System.arraycopy(a, 0, result, pos, a.length);
            pos += a.length;
        }
        return result;
    }
	
	public static boolean all(char[] a, char v) {
		for (int i = 0; i < a.length; i++) {
			if(a[i]!=v)return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(int[] a, int v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] != v) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(long[] a, long v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] != v) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(double[] a, double v) {
		for (int i = 0; i < a.length; i++) {
			if (Double.compare(a[i], v) != 0) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(boolean[] a, boolean v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] != v) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(float[] a, float v) {
		for (int i = 0; i < a.length; i++) {
			if (Float.compare(a[i], v) != 0) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(byte[] a, byte v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] != v) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定された値と等しいかを判定する。
	 * forall i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean all(short[] a, short v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] != v) return false;
		}
		return true;
	}

	/**
	 * 配列のすべての要素が指定されたオブジェクトと等しいかを判定する。
	 * forall i in [0, a.length), Objects.equals(a[i], v)
	 * 計算量: O(N)
	 *
	 * @param <T> 要素の型
	 * @param a 配列
	 * @param v 比較する値
	 * @return すべての要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static <T> boolean all(T[] a, T v) {
		for (int i = 0; i < a.length; i++) {
			if (!java.util.Objects.equals(a[i], v)) return false;
		}
		return true;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(char[] a, char v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == v) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(int[] a, int v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == v) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(long[] a, long v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == v) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(double[] a, double v) {
		for (int i = 0; i < a.length; i++) {
			if (Double.compare(a[i], v) == 0) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(boolean[] a, boolean v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == v) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(float[] a, float v) {
		for (int i = 0; i < a.length; i++) {
			if (Float.compare(a[i], v) == 0) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(byte[] a, byte v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == v) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定された値と等しいかを判定する。
	 * exists i in [0, a.length), a[i] == v
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static boolean any(short[] a, short v) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == v) return true;
		}
		return false;
	}

	/**
	 * 配列の少なくとも1つの要素が指定されたオブジェクトと等しいかを判定する。
	 * exists i in [0, a.length), Objects.equals(a[i], v)
	 * 計算量: O(N)
	 *
	 * @param <T> 要素の型
	 * @param a 配列
	 * @param v 比較する値
	 * @return 少なくとも1つの要素が等しい場合は true、それ以外は false
	 */
	// 未テスト
	public static <T> boolean any(T[] a, T v) {
		for (int i = 0; i < a.length; i++) {
			if (java.util.Objects.equals(a[i], v)) return true;
		}
		return false;
	}

	public static void decrementAll(int[][] a) {
		ArrayUtils2D.decrementAll(a);
	}
	
	public static void decrementAll(long[] a) {
		for (int i = 0; i < a.length; i++) {
			a[i]--;
		}
	}
	
	public static void incrementAll(long[] a) {
		for (int i = 0; i < a.length; i++) {
			a[i]++;
		}
	}
	
	public static void decrementAll(int[] a) {
		for (int i = 0; i < a.length; i++) {
			a[i]--;
		}
	}
	
	public static void incrementAll(int[] a) {
		for (int i = 0; i < a.length; i++) {
			a[i]++;
		}
	}
	
	public static <T> void swap(int i, int j, T[] A) {
		if (i == j)
			return;
		T tmp = A[i];
		A[i] = A[j];
		A[j] = tmp;
	}

	
	public static void swap(int i, int j, int[] A) {
		if (i == j)
			return;
		int tmp = A[i];
		A[i] = A[j];
		A[j] = tmp;
	}

	public static void swap(int i, int j, long[] A) {
		if (i == j)
			return;
		long tmp = A[i];
		A[i] = A[j];
		A[j] = tmp;
	}

	public static void swap(int i, int j, double[] A) {
		if (i == j)
			return;
		double tmp = A[i];
		A[i] = A[j];
		A[j] = tmp;
	}

	public static void swap(int i, int j, char[] A) {
		if (i == j)
			return;
		char tmp = A[i];
		A[i] = A[j];
		A[j] = tmp;
	}
	
	

	public static void swap(long[] A, long[] B) {
		if (A.length != B.length)
			throw new AssertionError();
		for (int i = 0; i < A.length; i++) {
			long tmp = A[i];
			A[i] = B[i];
			B[i] = tmp;
		}
	}
	
	public static void swapColumns(int i, int j, long[][] a) {
		ArrayUtils2D.swapColumns(i, j, a);
	}

	public static <T> void swapColumns(int i, int j, T[][] a) {
		ArrayUtils2D.swapColumns(i, j, a);
	}

	/**
	 * {0,1,..,n-1} から {start, start+1, .., end - 1} へのランダムな写像
	 * 
	 * @param lowerBound (inclusive)
	 * @param upperBound (exclusive)
	 * @param length
	 * @return
	 */
	public static int[] randomIntArray(int lowerBound, int upperBound, int length) {
		int[] ret = new int[length];
		Random rnd = new Random();
		Arrays.setAll(ret, i -> rnd.nextInt(lowerBound, upperBound));
		return ret;
	}
	
	
	public static int[][] randomIntTable(int lowerBound, int upperBound, int H, int W) {
		return ArrayUtils2D.randomIntTable(lowerBound, upperBound, H, W);
	}
	
	public static long[][] randomLongTable(long lowerBound, long upperBound, int H, int W) {
		return ArrayUtils2D.randomLongTable(lowerBound, upperBound, H, W);
	}
	
	
	/**
	 * {1,2,..,n} から {start, start+1, .., end - 1} へのランダムな写像
	 * 
	 * @param lowerBound (inclusive)
	 * @param upperBound (exclusive)
	 * @param length
	 * @return
	 */
	public static char[] randomCharArray(int length) {
		char[] ret = new char[length];
		Random rnd = new Random();
		for (int i = 0; i < ret.length; i++) {
			ret[i]=(char)('a'+rnd.nextInt(26));
		}
		return ret;
	}
	
	
	/**
	 * @param lowerBound (inclusive)
	 * @param upperBound (exclusive)
	 * @param length
	 * @return
	 */
	public static char[] randomABArray(int length) {
		char[] ret = new char[length];
		Random rnd = new Random();
		for (int i = 0; i < ret.length; i++) {
			ret[i]=(char)('a'+rnd.nextInt(2));
		}
		return ret;
	}
	
	/**
	 * {1,2,..,n} から [lower, upper) へのランダムな写像
	 * 
	 * @param lowerBound (inclusive)
	 * @param upperBound (exclusive)
	 * @param length
	 * @return
	 */
	public static double[] randomDoubleArray(double lowerBound, double upperBound, int length) {
		double[] ret = new double[length];
		Random rnd = new Random();
		Arrays.setAll(ret, i -> rnd.nextDouble(lowerBound, upperBound));
		return ret;
	}

	/**
	 * {1,2,..,n} から {start, start+1, .., end - 1} へのランダムな写像
	 * 
	 * @param start  (inclusive)
	 * @param end    (exclusive)
	 * @param length
	 * @return
	 */
	public static long[] randomLongArray(long start, long end, int length) {
		long[] ret = new long[length];
		Random rnd = new Random();
		Arrays.setAll(ret, i -> rnd.nextLong(start, end));
		return ret;
	}

	/**
	 * {start, start+1, .., end - 1}^n における辞書順の次の要素にAを変更する。
	 * 
	 * @param start  (inclusive)
	 * @param end    (exclusive)
	 * @param length
	 * @return
	 */
	public static boolean nextArray(int[] A, int start, int end) {
		int t = A.length - 1;
		while (t >= 0 && A[t] == end - 1)
			--t;
		if (t == -1)
			return false;
		A[t]++;
		for (int i = t + 1; i < A.length; ++i)
			A[i] = start;
		return true;
	}

	public static int[] range(int startInclusive, int endExclusive) {
		return IntStream.range(startInclusive, endExclusive).toArray();
	}
	
	public static boolean checkBounds(int i, int[] a) {
		return 0 <= i && i < a.length;
	}
	
	public static boolean checkBounds(int i, int j, int[][] a) {
		return ArrayUtils2D.checkBounds(i, j, a);
	}
	
	public static boolean checkBounds(int i, int j, int k, int[][][] a) {
		return 0 <= i && i < a.length && checkBounds(j, k, a[i]);
	}
	
	public static boolean checkBounds(int i, int j, int k, int l, int[][][][] a) {
		return 0 <= i && i < a.length && checkBounds(j, k, l, a[i]);
	}
	
	public static boolean checkBounds(int i, int j, int k, int l, int m, int[][][][][] a) {
		return 0 <= i && i < a.length && checkBounds(j, k, l, m, a[i]);
	}
	
	public static boolean checkBounds(int i, int j, int k, int l, int m, int n, int[][][][][][] a) {
		return 0 <= i && i < a.length && checkBounds(j, k, l, m, n, a[i]);
	}
	
   public static boolean checkBounds(int i, long[] a) {
        return 0 <= i && i < a.length;
    }

    public static boolean checkBounds(int i, int j, long[][] a) {
		return ArrayUtils2D.checkBounds(i, j, a);
	}

    public static boolean checkBounds(int i, int j, int k, long[][][] a) {
        return 0 <= i && i < a.length && checkBounds(j, k, a[i]);
    }

    public static boolean checkBounds(int i, int j, int k, int l, long[][][][] a) {
        return 0 <= i && i < a.length && checkBounds(j, k, l, a[i]);
    }

    public static boolean checkBounds(int i, int j, int k, int l, int m, long[][][][][] a) {
        return 0 <= i && i < a.length && checkBounds(j, k, l, m, a[i]);
    }

    public static boolean checkBounds(int i, int j, int k, int l, int m, int n, long[][][][][][] a) {
        return 0 <= i && i < a.length && checkBounds(j, k, l, m, n, a[i]);
    }

	public static <T> void fill(T[] a, T v) {
		Arrays.fill(a, v);
	}

	public static <T> void fill(T[][] a, T v) {
		ArrayUtils2D.fill(a, v);
	}
	
	public static <T> void fill(T[][][] a, T v) {
		for (int i = 0; i < a.length; i++) {
			fill(a[i],v);
		}
	}
	
	public static <T> void fill(T[][][][] a, T v) {
		for (int i = 0; i < a.length; i++) {
			fill(a[i],v);
		}
	}
    
	
	public static void fill(int[] a, int v) {
		Arrays.fill(a, v);
	}
	
	public static void fill(int[][] a, int v) {
		ArrayUtils2D.fill(a, v);
	}
	
	public static void fill(int[][][] a, int v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}
	

	public static void fill(int[][][][] a, int v) {
		for (int i = 0; i < a.length; ++i) {
			fill(a[i], v);
		}
	}

	public static void fill(int[][][][][] a, int v) {
		for (int i = 0; i < a.length; ++i) {
			fill(a[i], v);
		}
	}

	public static void fill(int[][][][][][] a, int v) {
		for (int i = 0; i < a.length; ++i) {
			fill(a[i], v);
		}
	}

	public static void fill(double[][] a, double v) {
		ArrayUtils2D.fill(a, v);
	}
	

	public static void fill(char[][] a, char v) {
		ArrayUtils2D.fill(a, v);
	}


	public static void fill(long[] a, long v) {
		Arrays.fill(a, v);
	}

	public static void fill(long[][] a, long v) {
		ArrayUtils2D.fill(a, v);
	}

	public static void fill(long[][][] a, long v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}
	
	public static void fill(long[][][][] a, long v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}
	
	public static void fill(long[][][][][] a, long v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}
	
	public static void fill(long[][][][][][] a, long v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}
	
	public static void fill(long[][][][][][][] a, long v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}


	public static void fill(double[][][] a, double v) {
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				for (int k = 0; k < a[i][j].length; ++k) {
					a[i][j][k] = v;
				}
			}
		}
	}

	public static void fill(char[][][] a, char v) {
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				for (int k = 0; k < a[i][j].length; ++k) {
					a[i][j][k] = v;
				}
			}
		}
	}
	
	public static void fill(boolean[] a, boolean v) {
		Arrays.fill(a, v);
	}
	
	public static void fill(boolean[][] a, boolean v) {
		ArrayUtils2D.fill(a, v);
	}

	public static void fill(boolean[][][] a, boolean v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}

	public static void fill(boolean[][][][] a, boolean v) {
		for (int i = 0; i < a.length; ++i) {
			ArrayUtils.fill(a[i], v);
		}
	}


	public static void fill(Object array, long value) {
		if (array == null)
			return;
		if (array instanceof long[]) {
			long[] arr = (long[]) array;
			for (int i = 0; i < arr.length; i++)
				arr[i] = value;
		} else {
			int len = Array.getLength(array);
			for (int i = 0; i < len; i++) {
				fill(Array.get(array, i), value);
			}
		}
	}

	public static void reverse(int[] a) {
		int s = 0;
		int t = a.length - 1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}

	/**
	 * a[start, end) を反転（インプレース）する。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 */
	// 未テスト
	public static void reverse(long[] a, int start, int end) {
		int s = start;
		int t = end - 1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}
	
	/**
	 * a[start, end) を反転（インプレース）する。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 */
	// 未テスト
	public static void reverse(char[] a, int start, int end) {
		int s = start;
		int t = end - 1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}
	
	/**
	 * a[start, end) を反転（インプレース）する。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 */
	// 未テスト
	public static <T> void reverse(T[] a, int start, int end) {
		int s = start;
		int t = end - 1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}
	
	public static void reverse(boolean[] a) {
		int s = 0;
		int t = a.length - 1;
		while (s < t) {
			{
				var tmp = a[s];
				a[s] = a[t];
				a[t] = tmp;
			}
			++s;
			--t;
		}
	}
	
	/**
	 * a[start, end)をreverse
	 * @param a
	 * @param start
	 * @param end
	 */
	public static void reverse(int[] a, int start, int end) {
		int s = start;
		int t = end-1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}
	
	public static void reverseCircular(int[] a, int l, int len) {
	    int n = a.length;
	    for (int k = 0; k < len / 2; k++) {
	        int i = (l + k) % n;
	        int j = (l + len - 1 - k) % n;
	        int tmp = a[i];
	        a[i] = a[j];
	        a[j] = tmp;
	    }
	}
	
	public static void reverse(long[] a) {
		int s = 0;
		int t = a.length - 1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}

	public static void reverse(double[] a) {
		int s = 0;
		int t = a.length - 1;
		while (s < t) {
			swap(s, t, a);
			++s;
			--t;
		}
	}
	/**
	 * swap(a[i][j], a[i][n-1-j]) for all j
	 * @param a
	 */
	public static void reverseHolizontally(int[][] a) {
		ArrayUtils2D.reverseHolizontally(a);
	}
	
	public static void reverseVertically(int[][] a) {
		ArrayUtils2D.reverseVertically(a);
	}
	
	public static void reverseVertically(long[][] a) {
		ArrayUtils2D.reverseVertically(a);
	}

	
	
	
	

	
	
	

	/**
	 * 配列を連結する
	 * 
	 * @param a
	 * @return
	 */
	public static long[] concat(long[]... a) {
		int len = 0;
		for (int i = 0; i < a.length; ++i) {
			len += a[i].length;
		}
		int src = 0;
		long[] ret = new long[len];
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				ret[src + j] = a[i][j];
			}
			src += a[i].length;
		}
		return ret;
	}
	
	
	public static double[] concat(double[]... a) {
		int len = 0;
		for (int i = 0; i < a.length; ++i) {
			len += a[i].length;
		}
		int src = 0;
		double[] ret = new double[len];
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				ret[src + j] = a[i][j];
			}
			src += a[i].length;
		}
		return ret;
	}
	
	public static int[] concat(int[]... a) {
		int len = 0;
		for (int i = 0; i < a.length; ++i) {
			len += a[i].length;
		}
		int src = 0;
		int[] ret = new int[len];
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				ret[src + j] = a[i][j];
			}
			src += a[i].length;
		}
		return ret;
	}

	
	
	public static String[] concat(String[]... a) {
		int len = 0;
		for (int i = 0; i < a.length; ++i) {
			len += a[i].length;
		}
		int src = 0;
		String[] ret = new String[len];
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				ret[src + j] = a[i][j];
			}
			src += a[i].length;
		}
		return ret;
	}

	
	public static boolean equals(long[] a, long[] b) {
		if (a.length != b.length)
			return false;
		for (int i = 0; i < a.length; ++i)
			if (a[i] != b[i])
				return false;
		return true;
	}
	
	public static boolean equals(int[] a, int[] b) {
		if (a.length != b.length)
			return false;
		for (int i = 0; i < a.length; ++i)
			if (a[i] != b[i])
				return false;
		return true;
	}
	
	public static boolean equals(double[] a, double[] b) {
		if (a.length != b.length)
			return false;
		for (int i = 0; i < a.length; ++i)
			if (a[i] != b[i])
				return false;
		return true;
	}
	
	public static boolean equals(char[] a, char[] b) {
		if (a.length != b.length)
			return false;
		for (int i = 0; i < a.length; ++i)
			if (a[i] != b[i])
				return false;
		return true;
	}
	
	/**
	 * ?をワイルドカードとして配列が等しいか判定
	 * @param a
	 * @param b
	 * @return
	 */
    boolean equalsWithWildCard(char[] a, char[] b) {
    	if(a.length != b.length) return false;
    	for (int i = 0; i < a.length; i++) {
    		if(a[i]!='?'&&b[i]!='?'&&a[i]!=b[i])return false;
		}
    	return true;
    }

	
	public static boolean equals(boolean[] a, boolean[] b) {
		if (a.length != b.length)
			return false;
		for (int i = 0; i < a.length; ++i)
			if (a[i] != b[i])
				return false;
		return true;
	}

	
	public static boolean equals(int[][] a, int[][] b) {
		return ArrayUtils2D.equals(a, b);
	}
	
	public static boolean equals(long[][] a, long[][] b) {
		return ArrayUtils2D.equals(a, b);
	}
	
	public static boolean equals(boolean[][] a, boolean[][] b) {
		return ArrayUtils2D.equals(a, b);
	}
	
	
	public static boolean equals(char[][] a, char[][] b) {
		return ArrayUtils2D.equals(a, b);
	}


	/**
	 * a.length が2冪を仮定
	 * 
	 * @param a
	 */
	public static void bitReveseOrder(long[] a) {
		int n = a.length;
		int cur = 0;
		for (int i = 0; i < n; ++i) {
			if (cur < i) {
				swap(i, cur, a);
			}
			for (int k = n / 2; k > (cur ^= k); k /= 2)
				;
		}
	}

	/**
	 * a.length が2冪を仮定
	 * 
	 * @param a
	 */
	public static void bitReveseOrder(int[] a) {
		int n = a.length;
		int cur = 0;
		for (int i = 0; i < n; ++i) {
			if (cur < i) {
				swap(i, cur, a);
			}
			for (int k = n / 2; k > (cur ^= k); k /= 2)
				;
		}
	}

	/**
	 * b[i] = a[1] + a[2] + .. + a[i]
	 * 
	 * @param a
	 * @param mod
	 * @return
	 */
	public static long[] prefixModSum(long[] a, long mod) {
		long[] b = new long[a.length];
		for (int i = 0; i < b.length; ++i) {
			b[i] = ((i == 0 ? 0 : b[i - 1]) + a[i]) % mod;
		}
		return b;
	}
	
	public static long[] prefixModSum(int[] a, long mod) {
		long[] b = new long[a.length];
		for (int i = 0; i < b.length; ++i) {
			b[i] = ((i == 0 ? 0 : b[i - 1]) + a[i]) % mod;
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最大値（suffix max）を計算します。
	 * b[i] = max(a[i], a[i+1], .., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最大値を格納した配列
	 */
	// 未テスト
	public static double[] suffixMax(double[] a) {
		double[] b = a.clone();
		for (int i = b.length-2; i>=0; --i) {
			b[i]=Math.max(b[i], b[i+1]);
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最大値（suffix max）を計算します。
	 * b[i] = max(a[i], a[i+1], .., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最大値を格納した配列
	 */
	// 未テスト
	public static float[] suffixMax(float[] a) {
		float[] b = a.clone();
		for (int i = b.length-2; i>=0; --i) {
			b[i]=Math.max(b[i], b[i+1]);
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最大値（suffix max）を計算します。
	 * b[i] = max(a[i], a[i+1], .., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最大値を格納した配列
	 */
	// 未テスト
	public static int[] suffixMax(int[] a) {
		int[] b = a.clone();
		for (int i = b.length-2; i>=0; --i) {
			b[i]=Math.max(b[i], b[i+1]);
		}
		return b;
	}
	
	
	/**
	 * b[i] = min(a[1], a[2], .., a[i])
	 * 
	 * @param a
	 * @return
	 */
	public static long[] prefixMin(long[] a) {
		long[] b = a.clone();
		for (int i = 1; i < b.length; ++i) {
			b[i]=Math.min(b[i], b[i-1]);
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最小値（suffix min）を計算します。
	 * b[i] = min(a[i], a[i+1], ..., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最小値を格納した配列
	 */
	// 未テスト
	public static long[] suffixMin(long[] a) {
		long[] b = a.clone();
		for (int i = b.length - 2; i >= 0; --i) {
			b[i] = Math.min(b[i], b[i + 1]);
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最小値（suffix min）を計算します。
	 * b[i] = min(a[i], a[i+1], ..., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最小値を格納した配列
	 */
	// 未テスト
	public static int[] suffixMin(int[] a) {
		int[] b = a.clone();
		for (int i = b.length - 2; i >= 0; --i) {
			b[i] = Math.min(b[i], b[i + 1]);
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最小値（suffix min）を計算します。
	 * b[i] = min(a[i], a[i+1], ..., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最小値を格納した配列
	 */
	// 未テスト
	public static double[] suffixMin(double[] a) {
		double[] b = a.clone();
		for (int i = b.length - 2; i >= 0; --i) {
			b[i] = Math.min(b[i], b[i + 1]);
		}
		return b;
	}

	/**
	 * 配列の各要素から末尾までの最小値（suffix min）を計算します。
	 * b[i] = min(a[i], a[i+1], ..., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから最小値を格納した配列
	 */
	// 未テスト
	public static float[] suffixMin(float[] a) {
		float[] b = a.clone();
		for (int i = b.length - 2; i >= 0; --i) {
			b[i] = Math.min(b[i], b[i + 1]);
		}
		return b;
	}

	/**
	 * @param a
	 * @return
	 */
	public static long[] suffixMax(long[] a) {
		long[] b = a.clone();
		for (int i = b.length-2; i>=0; --i) {
			b[i]=Math.max(b[i], b[i+1]);
		}
		return b;
	}
	
	
	/**
	 * b[i] = max_(j≠i) a[j]
	 * aの長さが1のときはLong.MIN_VALUEを返す。
	 * @param a
	 * @return
	 */
	public static long[] maxExceptSelf(long[] a) {
		long max=ArrayUtils.max(a);
		int cntMax=0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == max)++cntMax;
		}
		long[]ret=new long[a.length];
		Arrays.fill(ret, max);
		if (cntMax>=2) {
			return ret;
		} else {
			long secondMax = Long.MIN_VALUE;
			for (int i = 0; i < a.length; i++) {
				if (a[i] != max && secondMax < a[i]) {
					secondMax = a[i];
				}
			}
			for (int i = 0; i < a.length; i++) {
				if(a[i]==max)ret[i]=secondMax;
			}
			return ret;
		}
	}

	/**
	 * 自分以外の要素の最大値を計算する。
	 * b[i] = max_{j != i} a[j]
	 * a.length == 1 のときは b[0] = Integer.MIN_VALUE
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 自分以外の要素の最大値を格納した配列
	 */
	// 未テスト
	public static int[] maxExceptSelf(int[] a) {
		int max = ArrayUtils.max(a);
		int cntMax = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == max) ++cntMax;
		}
		int[] ret = new int[a.length];
		Arrays.fill(ret, max);
		if (cntMax >= 2) {
			return ret;
		} else {
			int secondMax = Integer.MIN_VALUE;
			for (int i = 0; i < a.length; i++) {
				if (a[i] != max && secondMax < a[i]) {
					secondMax = a[i];
				}
			}
			for (int i = 0; i < a.length; i++) {
				if (a[i] == max) ret[i] = secondMax;
			}
			return ret;
		}
	}
	
	
	
	/**
	 * b[i] = min_(j≠i) a[j]
	 * @param a
	 * @return
	 */
	public static long[] minExceptSelf(long[] a) {
		long min = ArrayUtils.min(a);
		int cntMin = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == min) ++cntMin;
		}
		long[] ret = new long[a.length];
		Arrays.fill(ret, min);
		if (cntMin >= 2) {
			return ret;
		} else {
			long secondMin = Long.MAX_VALUE;
			for (int i = 0; i < a.length; i++) {
				if (a[i] != min && a[i] < secondMin) {
					secondMin = a[i];
				}
			}
			for (int i = 0; i < a.length; i++) {
				if (a[i] == min) ret[i] = secondMin;
			}
			return ret;
		}
	}

	/**
	 * b[i] = min_(j≠i) a[j]
	 * @param a
	 * @return
	 */
	public static int[] minExceptSelf(int[] a) {
		int min = ArrayUtils.min(a);
		int cntMin = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == min) ++cntMin;
		}
		int[] ret = new int[a.length];
		Arrays.fill(ret, min);
		if (cntMin >= 2) {
			return ret;
		} else {
			int secondMin = Integer.MAX_VALUE;
			for (int i = 0; i < a.length; i++) {
				if (a[i] != min && a[i] < secondMin) {
					secondMin = a[i];
				}
			}
			for (int i = 0; i < a.length; i++) {
				if (a[i] == min) ret[i] = secondMin;
			}
			return ret;
		}
	}

	/**
	 * 2番目に大きい値を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static int secondMax(int[] a) {
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		for (int x : a) {
			if (x > max1) {
				max2 = max1;
				max1 = x;
			} else if (x > max2) {
				max2 = x;
			}
		}
		return max2;
	}

	/**
	 * 2番目に大きい値を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static long secondMax(long[] a) {
		long max1 = Long.MIN_VALUE;
		long max2 = Long.MIN_VALUE;
		for (long x : a) {
			if (x > max1) {
				max2 = max1;
				max1 = x;
			} else if (x > max2) {
				max2 = x;
			}
		}
		return max2;
	}

	/**
	 * 2番目に大きい値を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static double secondMax(double[] a) {
		double max1 = Double.NEGATIVE_INFINITY;
		double max2 = Double.NEGATIVE_INFINITY;
		for (double x : a) {
			if (x > max1) {
				max2 = max1;
				max1 = x;
			} else if (x > max2) {
				max2 = x;
			}
		}
		return max2;
	}

	/**
	 * 2番目に小さい値を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static int secondMin(int[] a) {
		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		for (int x : a) {
			if (x < min1) {
				min2 = min1;
				min1 = x;
			} else if (x < min2) {
				min2 = x;
			}
		}
		return min2;
	}

	/**
	 * 2番目に小さい値を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static long secondMin(long[] a) {
		long min1 = Long.MAX_VALUE;
		long min2 = Long.MAX_VALUE;
		for (long x : a) {
			if (x < min1) {
				min2 = min1;
				min1 = x;
			} else if (x < min2) {
				min2 = x;
			}
		}
		return min2;
	}

	/**
	 * 2番目に小さい値を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static double secondMin(double[] a) {
		double min1 = Double.POSITIVE_INFINITY;
		double min2 = Double.POSITIVE_INFINITY;
		for (double x : a) {
			if (x < min1) {
				min2 = min1;
				min1 = x;
			} else if (x < min2) {
				min2 = x;
			}
		}
		return min2;
	}

	
	
	
	/**
	 * b[i] = max(a[1], a[2], .., a[i])
	 * 
	 * @param a
	 * @return
	 */
	public static long[] prefixMax(long[] a) {
		long[] b = a.clone();
		for (int i = 1; i < b.length; ++i) {
			b[i]=Math.max(b[i], b[i-1]);
		}
		return b;
	}
	
	/**
	 * b[i] = max(a[1], a[2], .., a[i])
	 * 
	 * @param a
	 * @return
	 */
	public static void prefixMaxInplace(long[] a) {
		//https://atcoder.jp/contests/abc347/submissions/74038487
		for (int i = 1; i < a.length; ++i) {
			a[i]=Math.max(a[i], a[i-1]);
		}
	}
	
	public static void suffixMaxInplace(long[] a) {
		//https://atcoder.jp/contests/abc347/submissions/74038515
		for (int i = a.length-2; i >= 0; --i) {
			a[i]=Math.max(a[i], a[i+1]);
		}
	}
	
	/**
	 * 未テスト
	 * @param a
	 */
	public static void prefixMaxInplace(int[] a) {
	    for (int i = 1; i < a.length; ++i) {
	        a[i] = Math.max(a[i], a[i - 1]);
	    }
	}

	/**
	 * 未テスト
	 * @param a
	 */
	public static void suffixMaxInplace(int[] a) {
	    for (int i = a.length - 2; i >= 0; --i) {
	        a[i] = Math.max(a[i], a[i + 1]);
	    }
	}

	/**
	 * 配列の各要素から末尾までの最大値（suffix max）をインプレースで計算します。
	 * a[i] = max(a[i], a[i+1], .., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 */
	// 未テスト
	public static void suffixMaxInplace(double[] a) {
		for (int i = a.length-2; i >= 0; --i) {
			a[i]=Math.max(a[i], a[i+1]);
		}
	}

	/**
	 * 配列の各要素から末尾までの最大値（suffix max）をインプレースで計算します。
	 * a[i] = max(a[i], a[i+1], .., a[a.length-1])
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 */
	// 未テスト
	public static void suffixMaxInplace(float[] a) {
		for (int i = a.length-2; i >= 0; --i) {
			a[i]=Math.max(a[i], a[i+1]);
		}
	}

	/**
	 * 未テスト
	 * @param a
	 */
	public static void prefixMinInplace(long[] a) {
	    for (int i = 1; i < a.length; ++i) {
	        a[i] = Math.min(a[i], a[i - 1]);
	    }
	}

	/**
	 * 未テスト
	 * @param a
	 */
	public static void suffixMinInplace(long[] a) {
	    for (int i = a.length - 2; i >= 0; --i) {
	        a[i] = Math.min(a[i], a[i + 1]);
	    }
	}

	/**
	 * 未テスト
	 * @param a
	 */
	public static void prefixMinInplace(int[] a) {
	    for (int i = 1; i < a.length; ++i) {
	        a[i] = Math.min(a[i], a[i - 1]);
	    }
	}

	/**
	 * @param a
	 */
	public static void suffixMinInplace(int[] a) {
		//https://atcoder.jp/contests/abc452/submissions/74695652
		for (int i = a.length - 2; i >= 0; --i) {
	        a[i] = Math.min(a[i], a[i + 1]);
	    }
	}

	
	/**
	 * b[i] = max(a[1], a[2], .., a[i])
	 * 
	 * @param a
	 * @return
	 */
	public static int[] prefixMax(int[] a) {
		int[] b = a.clone();
		for (int i = 1; i < b.length; ++i) {
			b[i]=Math.max(b[i], b[i-1]);
		}
		return b;
	}
	
	
	public static long[][] prefixMax(long[][] a) {
		return ArrayUtils2D.prefixMax(a);
	}
	
	public static long[][] prefixMaxFromLeftBottom(long[][] a) {
		return ArrayUtils2D.prefixMaxFromLeftBottom(a);
	}

	
	/**
	 * b[i] = a[1] + a[2] + .. + a[i]
	 * 
	 * @param a
	 * @return
	 */
	public static long[] prefixSum(long[] a) {
		long[] b = new long[a.length];
		for (int i = 0; i < b.length; ++i) {
			b[i] = (i == 0 ? 0 : b[i - 1]) + a[i];
		}
		return b;
	}
	

	public static long[] prefixSum(int[] a) {
		long[] b = new long[a.length];
		for (int i = 0; i < b.length; ++i) {
			b[i] = (i == 0 ? 0 : b[i - 1]) + a[i];
		}
		return b;
	}
	
	/**
	 * b[i][j] = Σ[i'≤i and j'≤j] a[i'][j']
	 * 
	 * @param a
	 * @return
	 */
	public static long[][] prefixSum(long[][] a) {
		return ArrayUtils2D.prefixSum(a);
	}
	
	
	/**
	 * prefixSumの逆操作
	 * 
	 * a[i][j] = Σ[i'≤i and j'≤j] b[i'][j']
	 * 
	 * 
	 * 
	 * @param a
	 * @return
	 */
	public static long[][] prefixDiff(long[][] a) {
		return ArrayUtils2D.prefixDiff(a);
	}
	
	
	/**
	 * b[i][j][k] = Σ[i'≤i and j'≤j and k' ≤ k] a[i'][j'][k']
	 * 
	 * @param a
	 * @return
	 */
	public static long[][][] prefixSum(long[][][] a) {
		long[][][] b = new long[a.length][][];
		for (int i = 0; i < b.length; ++i) {
			b[i] = ArrayUtils.prefixSum(a[i]);
		}
		for (int i = 1; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				for (int k = 0; k < a[i][j].length; k++) {
					b[i][j][k] += b[i-1][j][k];
				}
			}
		}
		return b;
	}
	

	/**
	 * b[i] = a[1] + a[2] + .. + a[i - 1]
	 * 
	 * @param a
	 * @return
	 */
	public static long[] prefixSumFromEmpty(long[] a) {
		long[] b = new long[a.length + 1];
		for (int i = 1; i < b.length; ++i) {
			b[i] = b[i - 1] + a[i - 1];
		}
		return b;
	}
	
	public static double[] prefixSumFromEmpty(double[] a) {
		double[] b = new double[a.length + 1];
		for (int i = 1; i < b.length; ++i) {
			b[i] = b[i - 1] + a[i - 1];
		}
		return b;
	}
	
	
	/**
	 * b[i] = a[1] + a[2] + .. + a[i - 1]
	 * 
	 * @param a
	 * @return
	 */
	public static int[] prefixSumFromEmptyAsInt(int[] a) {
		int[] b = new int[a.length + 1];
		for (int i = 1; i < b.length; ++i) {
			b[i] = b[i - 1] + a[i - 1];
		}
		return b;
	}
	
	/**
	 * b[i] = a[1] + a[2] + .. + a[i - 1]
	 * 
	 * @param a
	 * @return
	 */
	public static long[] prefixSumFromEmpty(int[] a) {
		long[] b = new long[a.length + 1];
		for (int i = 1; i < b.length; ++i) {
			b[i] = b[i - 1] + a[i - 1];
		}
		return b;
	}

	public static double[] prefixSum(double[] a) {
		double[] b = new double[a.length];
		for (int i = 0; i < b.length; ++i) {
			b[i] = (i == 0 ? 0 : b[i - 1]) + a[i];
		}
		return b;
	}

	/**
	 * 配列の累積後ろから和（suffix sum）を計算します。
	 * b[i] = a[i] + a[i+1] + .. + a[a.length-1]
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから和を格納した配列
	 */
	// 未テスト
	public static double[] suffixSum(double[] a) {
		double[] b = new double[a.length];
		if (a.length > 0) {
			b[a.length - 1] = a[a.length - 1];
			for (int i = a.length - 2; i >= 0; --i) {
				b[i] = b[i + 1] + a[i];
			}
		}
		return b;
	}

	/**
	 * 配列の累積後ろから和（suffix sum）を計算します。
	 * b[i] = a[i] + a[i+1] + .. + a[a.length-1]
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから和を格納した配列
	 */
	// 未テスト
	public static float[] suffixSum(float[] a) {
		float[] b = new float[a.length];
		if (a.length > 0) {
			b[a.length - 1] = a[a.length - 1];
			for (int i = a.length - 2; i >= 0; --i) {
				b[i] = b[i + 1] + a[i];
			}
		}
		return b;
	}

	/**
	 * 配列の累積後ろから和（suffix sum）を計算します。
	 * b[i] = a[i] + a[i+1] + .. + a[a.length-1]
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから和を格納した配列
	 */
	// 未テスト
	public static long[] suffixSum(long[] a) {
		long[] b = new long[a.length];
		if (a.length > 0) {
			b[a.length - 1] = a[a.length - 1];
			for (int i = a.length - 2; i >= 0; --i) {
				b[i] = b[i + 1] + a[i];
			}
		}
		return b;
	}

	/**
	 * 配列の累積後ろから和（suffix sum）を計算します。
	 * b[i] = a[i] + a[i+1] + .. + a[a.length-1]
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 累積後ろから和を格納した配列
	 */
	// 未テスト
	public static long[] suffixSum(int[] a) {
		long[] b = new long[a.length];
		if (a.length > 0) {
			b[a.length - 1] = a[a.length - 1];
			for (int i = a.length - 2; i >= 0; --i) {
				b[i] = b[i + 1] + a[i];
			}
		}
		return b;
	}
	
	public static long[] undoSuffixSum(long[] a) {
	    long[] b = new long[a.length];
	    for (int i = 0; i + 1 < a.length; ++i) {
	        b[i] = a[i] - a[i + 1];
	    }
	    if (a.length > 0) {
	        b[a.length - 1] = a[a.length - 1];
	    }
	    return b;
	}

	/**
	 * 長さ a.length + 1 の累積後ろから和（suffix sum）を計算します。a.length番目の要素は0.0f。
	 * b[i] = a[i] + a[i+1] + .. + a[a.length-1], かつ b[a.length] = 0.0f
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 長さ a.length + 1 の累積後ろから和を格納した配列
	 */
	// 未テスト
	public static float[] suffixSumFromEmpty(float[] a) {
		float[] b = new float[a.length + 1];
		for (int i = a.length - 1; i >= 0; --i) {
			b[i] = b[i + 1] + a[i];
		}
		return b;
	}

	/**
	 * 長さ a.length + 1 の累積後ろから和（suffix sum）を計算します。a.length番目の要素は0.0。
	 * b[i] = a[i] + a[i+1] + .. + a[a.length-1], かつ b[a.length] = 0.0
	 * 計算量: O(N)
	 *
	 * @param a 入力配列
	 * @return 長さ a.length + 1 の累積後ろから和を格納した配列
	 */
	// 未テスト
	public static double[] suffixSumFromEmpty(double[] a) {
		double[] b = new double[a.length + 1];
		for (int i = a.length - 1; i >= 0; --i) {
			b[i] = b[i + 1] + a[i];
		}
		return b;
	}

	/**
	 * 長さa.length+1のsuffix sumを返す。a.length番目は0。
	 * @param a
	 * @return
	 */
	public static long[] suffixSumFromEmpty(long[] a) {
		long[] b = new long[a.length + 1];
		for (int i = a.length - 1; i >= 0; --i) {
			b[i] = b[i + 1] + a[i];
		}
		return b;
	}
	
	/**
	 * 長さa.length+1のsuffix sumを返す。a.length番目は0。
	 * @param a
	 * @return
	 */
	public static long[] suffixSumFromEmpty(int[] a) {
		long[] b = new long[a.length + 1];
		for (int i = a.length - 1; i >= 0; --i) {
			b[i] = b[i + 1] + a[i];
		}
		return b;
	}
	
	/**
	 * 長さa.length+1のsuffix sumを返す。a.length番目は0。
	 * @param a
	 * @return
	 */
	public static long[] suffixModSum(int[] a, long mod) {
		long[] b = new long[a.length+1];
		for (int i = b.length - 2; i >= 0; --i) {
			b[i] = (i == b.length - 1 ? 0 : b[i + 1]) + a[i];
			b[i]%=mod;
		}
		return b;
	}

	public static boolean[] prefixAnd(boolean[] a) {
		boolean[] b = new boolean[a.length];
		for (int i = 0; i < b.length; ++i) {
			b[i] = (i == 0 ? true : b[i - 1]) && a[i];
		}
		return b;
	}
	
	public static boolean[] prefixAndFromEmpty(boolean[] a) {
		//https://atcoder.jp/contests/abc386/submissions/74419228
		boolean[] b = new boolean[a.length + 1];
		b[0] = true;
		for (int i = 0; i < a.length; ++i) {
			b[i + 1] = b[i] && a[i];
		}
		return b;
	}
	
	public static boolean[] suffixAnd(boolean[] a) {
		boolean[] b = new boolean[a.length];
		for (int i = b.length - 1; i >= 0; --i) {
			b[i] = (i == a.length - 1 ? true : b[i + 1]) && a[i];
		}
		return b;
	}
	
	public static boolean[] suffixAndFromEmpty(boolean[] a) {
		//https://atcoder.jp/contests/abc386/submissions/74419228
		boolean[] b = new boolean[a.length + 1];
		b[b.length - 1] = true;
		for (int i = a.length - 1; i >= 0; --i) {
			b[i] = b[i + 1] && a[i];
		}
		return b;
	}
	
	/**
	 * a[i]=b[0]+b[1]+..+b[i]が与えられたき
	 * b[i]=a[i]-a[i-1]
	 * となるbを返す。b.length=a.length。
	 * @param a
	 * @return
	 */
	public static long[] prefixDiff(int[] a) {
		long[]b=new long[a.length];
		for (int i = a.length - 1; i >= 0; i--) {
			b[i]=a[i]-(i==0?0:a[i-1]);
		}
		return b;
	}
	
	/**
	 * a[i]=b[0]+b[1]+..+b[i]が与えられたき
	 * b[i]=a[i]-a[i-1]
	 * となる長さa.lengthのbを返す。ただしa[-1]=0
	 * @param a
	 * @return
	 */
	public static long[] prefixDiff(long[] a) {
		long[]b=new long[a.length];
		for (int i = a.length - 1; i >= 0; i--) {
			b[i]=a[i]-(i==0?0:a[i-1]);
		}
		return b;
	}
	
	/**
	 * a[i]=b[0] xor b[1] xor ..xor b[i]が与えられたき
	 * b[i]=a[i] xor a[i-1]
	 * となるbを返す。
	 * @param b
	 * @return
	 */
	public static int[] xordiff(int[] a) {
		int[]b=new int[a.length];
		for (int i = b.length - 1; i >= 0; i--) {
			b[i]=a[i]^(i==0?0:a[i-1]);
		}
		return b;
	}
	
	public static long[][] copyOf(long[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}
	
	public static long[][][] copyOf(long[][][] a, int length0, int length1, int length2) {
		long[][][]b=new long[length0][length1][length2];
		for (int i = 0; i < Math.min(a.length, length0); i++) {
			for (int j = 0; j < Math.min(a[i].length, length1); j++) {
				for (int k = 0; k < Math.min(a[i][j].length, length2); ++k) {
					b[i][j][k]=a[i][j][k];
				}
			}
		}
		return b;
	}
	
	public static long[][][][] copyOf(long[][][][] a, int length0, int length1, int length2, int length3) {
		long[][][][]b=new long[length0][length1][length2][length3];
		for (int i = 0; i < Math.min(a.length, length0); i++) {
			for (int j = 0; j < Math.min(a[i].length, length1); j++) {
				for (int k = 0; k < Math.min(a[i][j].length, length2); ++k) {
					for (int l = 0; l < Math.min(a[i][j][k].length, length3); ++l) {
						b[i][j][k][l]=a[i][j][k][l];
					}
				}
			}
		}
		return b;
	}
	
	public static int[][] copyOf(int[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}

	public static short[][] copyOf(short[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}

	public static byte[][] copyOf(byte[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}

	public static char[][] copyOf(char[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}

	public static boolean[][] copyOf(boolean[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}

	public static float[][] copyOf(float[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}

	public static double[][] copyOf(double[][] a, int length0, int length1) {
		return ArrayUtils2D.copyOf(a, length0, length1);
	}
	
	public static int[][] copyOfRange2D(int[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static long[][] copyOfRange2D(long[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static short[][] copyOfRange2D(short[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static byte[][] copyOfRange2D(byte[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static char[][] copyOfRange2D(char[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static boolean[][] copyOfRange2D(boolean[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static float[][] copyOfRange2D(float[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static double[][] copyOfRange2D(double[][] a, int rowFrom, int colFrom, int rowTo, int colTo) {
		return ArrayUtils2D.copyOfRange2D(a, rowFrom, colFrom, rowTo, colTo);
	}

	public static int[] copy(int[] a) {
		return Arrays.copyOf(a, a.length);
	}

	public static long[] copy(long[] a) {
		return Arrays.copyOf(a, a.length);
	}
	
	public static char[] copy(char[] cs) {
		return Arrays.copyOf(cs, cs.length);
	}
	
	public static boolean[] copy(boolean[] a) {
		return Arrays.copyOf(a, a.length);
	}
	
	public static boolean[][] copy(boolean[][] a) {
		return ArrayUtils2D.copy(a);
	}
	
	public static long[] tolong(int[] a) {
		long[] ret=new long[a.length];
		for (int i = 0; i < a.length; i++) {
			ret[i]=a[i];
		}
		return ret;
	}
	
	public static long[][] tolong(int[][] a) {
		return ArrayUtils2D.tolong(a);
	}

	public static int[][] copy(int[][] a) {
		return ArrayUtils2D.copy(a);
	}

	public static char[][] copy(char[][] a) {
		return ArrayUtils2D.copy(a);
	}

	public static long[][] copy(long[][] a) {
		return ArrayUtils2D.copy(a);
	}
	
	/**
	 * double 配列のディープコピーを作成します。
	 * O(N)
	 */
	// 未テスト
	public static double[] copy(double[] a) {
		return Arrays.copyOf(a, a.length);
	}

	/**
	 * double 2次元配列のディープコピーを作成します。
	 * O(NM)
	 */
	// 未テスト
	public static double[][] copy(double[][] a) {
		return ArrayUtils2D.copy(a);
	}

	public static long[][][] copy(long[][][] a) {
		long[][][] b = new long[a.length][][];
		for (int i = 0; i < b.length; i++) {
			b[i]=ArrayUtils.copy(a[i]);	
		}
		return b;
	}
	
	public static int[][][] copy(int[][][] a) {
		int[][][] b = new int[a.length][][];
		for (int i = 0; i < b.length; i++) {
			b[i]=ArrayUtils.copy(a[i]);	
		}
		return b;
	}

	/**
	 * 2次元 double 配列の累積和を求めます。
	 * O(NM)
	 */
	// 未テスト
	public static double[][] prefixSum(double[][] a) {
		return ArrayUtils2D.prefixSum(a);
	}
	
	public static long[][][][] copy(long[][][][] a) {
		long[][][][] b = new long[a.length][][][];
		for (int i = 0; i < b.length; i++) {
			b[i]=ArrayUtils.copy(a[i]);	
		}
		return b;
	}

	public static char[][] rotateRightJagged(char[][] a, char pad) {
		return ArrayUtils2D.rotateRightJagged(a, pad);
	}
	
	public static char[][] rotateRightGrid(char[][] a) {
		return ArrayUtils2D.rotateRightGrid(a);
	}

	public static int[][] rotateRightGrid(int[][] a) {
		return ArrayUtils2D.rotateRightGrid(a);
	}
	
	public static long[][] rightRotateGrid(long[][] a) {
		return ArrayUtils2D.rightRotateGrid(a);
	}

	/**
	 * 未テスト
	 *
	 * 2次元配列を反時計回りに90度回転した2次元配列を返します。
	 * 長さ H, W の2次元配列 a に対し、戻り値の配列 b は W x H の2次元配列であり、
	 * すべての 0 <= i < H, 0 <= j < W に対し b[W - 1 - j][i] = a[i][j] が成り立ちます。
	 *
	 * 計算量: O(HW)
	 *
	 * @param a 反時計回りに回転させる2次元配列
	 * @return 反時計回りに90度回転した2次元配列
	 */
	public static char[][] rotateLeftGrid(char[][] a) {
		return ArrayUtils2D.rotateLeftGrid(a);
	}

	/**
	 * 未テスト
	 *
	 * 2次元配列を反時計回りに90度回転した2次元配列を返します。
	 * 長さ H, W の2次元配列 a に対し、戻り値の配列 b は W x H の2次元配列であり、
	 * すべての 0 <= i < H, 0 <= j < W に対し b[W - 1 - j][i] = a[i][j] が成り立ちます。
	 *
	 * 計算量: O(HW)
	 *
	 * @param a 反時計回りに回転させる2次元配列
	 * @return 反時計回りに90度回転した2次元配列
	 */
	public static int[][] rotateLeftGrid(int[][] a) {
		return ArrayUtils2D.rotateLeftGrid(a);
	}

	/**
	 * 未テスト
	 *
	 * 2次元配列を反時計回りに90度回転した2次元配列を返します。
	 * 長さ H, W の2次元配列 a に対し、戻り値の配列 b は W x H の2次元配列であり、
	 * すべての 0 <= i < H, 0 <= j < W に対し b[W - 1 - j][i] = a[i][j] が成り立ちます。
	 *
	 * 計算量: O(HW)
	 *
	 * @param a 反時計回りに回転させる2次元配列
	 * @return 反時計回りに90度回転した2次元配列
	 */
	public static long[][] rotateLeftGrid(long[][] a) {
		return ArrayUtils2D.rotateLeftGrid(a);
	}
	
	public static void rotate180(long[][] a) {
		ArrayUtils2D.rotate180(a);
	}
	
	public static void rotate180(int[][] a) {
		ArrayUtils2D.rotate180(a);
	}
	
	public static void rotate180(char[][] a) {
		ArrayUtils2D.rotate180(a);
	}
	
	public static double sum(double[] a) {
		double ret = 0;
		for (double val : a)
			ret += val;
		return ret;
	}

	
	public static long sum(int[] a) {
		long ret = 0;
		for (int val : a)
			ret += val;
		return ret;
	}
	
	public static long sum(int[][] a) {
		return ArrayUtils2D.sum(a);
	}
	
	public static double sum(double[][] a) {
		return ArrayUtils2D.sum(a);
	}
	
	public static long sum(long[] a) {
		long ret = 0;
		for (long val : a)
			ret += val;
		return ret;
	}
	
	public static long sum(List<? extends Number> list) {
	    long ret = 0;
	    for (Number val : list) {
	        ret += val.longValue();
	    }
	    return ret;
	}
	
	public static long modSum(long[] a, long mod) {
		Fp mo=new Fp(mod);
		long ret = 0;
		for (long val : a) {
			ret += val;
			ret=mo.reduce(ret);
		}
		return ret;
	}
	
	public static long modSum(int[] a, long mod) {
		Fp mo=new Fp(mod);
		long ret = 0;
		for (int val : a) {
			ret += val;
			ret=mo.reduce(ret);
		}
		return ret;
	}
	
	public static long modSum(long[][] a, long mod) {
		return ArrayUtils2D.modSum(a, mod);
	}
	
	
	public static long modSum(int[][] a, long mod) {
		return ArrayUtils2D.modSum(a, mod);
	}
	
	public static long modSum(long[][][] a, long mod) {
		Fp mo=new Fp(mod);
		long ret = 0;
		for (var vals : a) {
			ret += modSum(vals, mod);
			ret=mo.reduce(ret);
		}
		return ret;
	}

	public static long product(long[] a) {
		long ret = 1;
		for (long val : a)
			ret *= val;
		return ret;
	}
	
	public static long product(int[] a) {
		long ret = 1;
		for (long val : a)
			ret *= val;
		return ret;
	}

	
	public static long bitand(long[] a) {
		long ret = Longs.bitmask(64);
		for (long val : a)
			ret&=val;
		return ret;
	}
	
	public static long bitor(long[] a) {
		long ret = 0;
		for (long val : a)
			ret|=val;
		return ret;
	}
	
	/**
	 * 配列を連結する
	 * 
	 * @param a
	 * @return
	 */
	public static char[] concat(char[]... a) {
		int len = 0;
		for (int i = 0; i < a.length; ++i) {
			len += a[i].length;
		}
		int src = 0;
		char[] ret = new char[len];
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < a[i].length; ++j) {
				ret[src + j] = a[i][j];
			}
			src += a[i].length;
		}
		return ret;
	}

	public static void reverse(char[] z) {
		int s = 0;
		int t = z.length - 1;
		while (s < t) {
			ArrayUtils.swap(s, t, z);
			++s;
			--t;
		}
	}
	

	public static <T> void reverse(T[] z) {
		int s = 0;
		int t = z.length - 1;
		while (s < t) {
			ArrayUtils.swap(s, t, z);
			++s;
			--t;
		}
	}


	/***
	 * min以上max未満の整数からなる配列aを0以上の整数に送る全単射な関数。 
	 * 長さも覚えている。aの辞書順に0,1,2,..を割り当てている。0は空文字列。
	 * https://atcoder.jp/contests/abc305/submissions/72134375
	 * @param minInclusive
	 * @param maxInclusive
	 * @param a
	 * @return
	 */
	public static long lexrank(int minInclusive, int maxExclusive, int[] a) {
		// r=maxExclusive-minInclusive と置くと
		// 長さ n=a.length未満（0含む）の数はk=1+r+..+r^{n-1}=(1-r^n)/(1-r)
		long r=maxExclusive-minInclusive;
		int n=a.length;
		long k=(MathUtils.pow(r, n)-1)/(r-1);
		long sum = 0;
		for (int i = 0; i < a.length; ++i) {
			sum *= r;
			sum += a[i] - minInclusive;
		}
		return sum+k;
	}
	
	
	
	/***
	 * min以上max未満の整数からなる配列aを0以上の整数に送る全単射な関数。 
	 * 長さも覚えている。aの辞書順に0,1,2,..を割り当てている。0は空文字列。
	 * 
	 * @param minInclusive
	 * @param maxInclusive
	 * @param a
	 * @return
	 */
	public static long lexrank(long minInclusive, long maxExclusive, long[] a) {
		// r=maxExclusive-minInclusive と置くと
		// 長さ n=a.length未満（0含む）の数はk=1+r+..+r^{n-1}=(1-r^n)/(1-r)
		long r=maxExclusive-minInclusive;
		int n=a.length;
		long k=(MathUtils.pow(r, n)-1)/(r-1);
		long sum = 0;
		for (int i = 0; i < a.length; ++i) {
			sum *= r;
			sum += a[i] - minInclusive;
		}
		return sum+k;
	}

	public static long rollingHash(int radix, int[] a) {
		long sum = 0;
		for (int i = 0; i < a.length; ++i) {
			sum *= radix;
			sum += a[i];
		}
		return sum;
	}
	
	public static int[] unrollingHash(long hash, int radix) {
		if(hash<=0)throw new AssertionError();
		ArrayList<Integer>ret=new ArrayList<>();
		while(hash!=0) {
			ret.add((int)(hash%radix));
			hash/=radix;
		}
		Collections.reverse(ret);
		return ret.stream().mapToInt(Integer::intValue).toArray();
	}
	
	public static int[] unrollingHash(long hash, int radix, int length) {
		if(hash<0)throw new AssertionError();
		ArrayList<Integer>ret=new ArrayList<>();
		for (int i=0;i<length; ++i) {
			ret.add((int)(hash%radix));
			hash/=radix;
		}
		Collections.reverse(ret);
		return ret.stream().mapToInt(Integer::intValue).toArray();
	}
	

	public static int[] subSequence(int[] a, int subset) {
		int[] ret = new int[Integer.bitCount(subset)];
		int idx = 0;
		for (int i = 0; i < a.length; ++i) {
			if ((subset >> i) % 2 == 1) {
				ret[idx++] = a[i];
			}
		}
		return ret;
	}

	public static long[] subSequence(long[] a, int subset) {
		long[] ret = new long[Integer.bitCount(subset)];
		int idx = 0;
		for (int i = 0; i < a.length; ++i) {
			if ((subset >> i) % 2 == 1) {
				ret[idx++] = a[i];
			}
		}
		return ret;
	}

	public static double[] subSequence(double[] a, int subset) {
		double[] ret = new double[Integer.bitCount(subset)];
		int idx = 0;
		for (int i = 0; i < a.length; ++i) {
			if ((subset >> i) % 2 == 1) {
				ret[idx++] = a[i];
			}
		}
		return ret;
	}

	public static char[] subSequence(char[] a, int subset) {
		char[] ret = new char[Integer.bitCount(subset)];
		int idx = 0;
		for (int i = 0; i < a.length; ++i) {
			if ((subset >> i) % 2 == 1) {
				ret[idx++] = a[i];
			}
		}
		return ret;
	}
	
	public static void sort(long[] a, Comparator<Long> cmp) {
        Long[] A = new Long[a.length];
        for (int i = 0; i < a.length; i++) {
			A[i]=a[i];
		}
        Arrays.sort(A, cmp);
        for (int i = 0; i < a.length; i++) a[i] = A[i];
        return;
	}

	
	/***
	 * a[i] = max a となる最小のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int argMax(int[] a) {
		int ret = 0;
		for (int i = 0; i < a.length; ++i) {
			if (a[i] > a[ret])
				ret = i;
		}
		return ret;
	}
	
	/***
	 * a[i] = max a となるiのリストを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int[] argMaxes(int[] a) {
		int[] ret = new int[a.length];
		int size = 0;
		int max=max(a);
		for (int i = 0; i < a.length; ++i) {
			if (a[i] == max) ret[size++]=i;
		}
		return Arrays.copyOf(ret, size);
	}
	
	/**
	 * (-a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2のときはエラー。
	 *
	 * @param a
	 * @return 
	 * @complexity
	 */
	public static int argSecondMax(int[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMax = -1;
	    int argSecondMax = -1;
	    for (int i = 0; i < a.length; i++) {
	        if (argMax == -1 || a[i] > a[argMax]) {
	            argSecondMax = argMax;
	            argMax = i;
	        } else if (argSecondMax == -1 || a[i] > a[argSecondMax]) {
	            argSecondMax = i;
	        }
	    }
	    return argSecondMax;
	}
	
	/**
	 * (-a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2のときはエラー。
	 *
	 * @param a
	 * @return 
	 * @complexity
	 */
	public static int argSecondMax(long[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMax = -1;
	    int argSecondMax = -1;
	    for (int i = 0; i < a.length; i++) {
	        if (argMax == -1 || a[i] > a[argMax]) {
	            argSecondMax = argMax;
	            argMax = i;
	        } else if (argSecondMax == -1 || a[i] > a[argSecondMax]) {
	            argSecondMax = i;
	        }
	    }
	    return argSecondMax;
	}

	/**
	 * (-a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2のときはエラー。
	 *
	 * @param a
	 * @return 
	 * @complexity
	 */
	public static int argSecondMax(double[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMax = -1;
	    int argSecondMax = -1;
	    for (int i = 0; i < a.length; i++) {
	        if (argMax == -1 || a[i] > a[argMax]) {
	            argSecondMax = argMax;
	            argMax = i;
	        } else if (argSecondMax == -1 || a[i] > a[argSecondMax]) {
	            argSecondMax = i;
	        }
	    }
	    return argSecondMax;
	}	
	
	/**
	 * (-a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2のときはエラー。
	 *
	 * @param a
	 * @return 
	 * @complexity
	 */
	public static int argSecondMax(char[] a) {
		if (a.length <= 1) throw new AssertionError();
	    int argMax = -1;
	    int argSecondMax = -1;
	    for (int i = 0; i < a.length; i++) {
	        if (argMax == -1 || a[i] > a[argMax]) {
	            argSecondMax = argMax;
	            argMax = i;
	        } else if (argSecondMax == -1 || a[i] > a[argSecondMax]) {
	            argSecondMax = i;
	        }
	    }
	    return argSecondMax;
	}

	/**
	 * (a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2 のときはエラー。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @return 2 番目に小さい要素の添字
	 */
	// 未テスト
	public static int argSecondMin(int[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMin = -1;
		int argSecondMin = -1;
		for (int i = 0; i < a.length; i++) {
			if (argMin == -1 || a[i] < a[argMin]) {
				argSecondMin = argMin;
				argMin = i;
			} else if (argSecondMin == -1 || a[i] < a[argSecondMin]) {
				argSecondMin = i;
			}
		}
		return argSecondMin;
	}

	/**
	 * (a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2 のときはエラー。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @return 2 番目に小さい要素の添字
	 */
	// 未テスト
	public static int argSecondMin(long[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMin = -1;
		int argSecondMin = -1;
		for (int i = 0; i < a.length; i++) {
			if (argMin == -1 || a[i] < a[argMin]) {
				argSecondMin = argMin;
				argMin = i;
			} else if (argSecondMin == -1 || a[i] < a[argSecondMin]) {
				argSecondMin = i;
			}
		}
		return argSecondMin;
	}

	/**
	 * (a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2 のときはエラー。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @return 2 番目に小さい要素の添字
	 */
	// 未テスト
	public static int argSecondMin(double[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMin = -1;
		int argSecondMin = -1;
		for (int i = 0; i < a.length; i++) {
			if (argMin == -1 || a[i] < a[argMin]) {
				argSecondMin = argMin;
				argMin = i;
			} else if (argSecondMin == -1 || a[i] < a[argSecondMin]) {
				argSecondMin = i;
			}
		}
		return argSecondMin;
	}

	/**
	 * (a[i], i) の辞書順で 2 番目に小さい要素の添字を返す。
	 * 値が等しい場合は添字が小さい方を優先する。 a.length < 2 のときはエラー。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @return 2 番目に小さい要素の添字
	 */
	// 未テスト
	public static int argSecondMin(char[] a) {
		if (a.length <= 1) throw new AssertionError();
		int argMin = -1;
		int argSecondMin = -1;
		for (int i = 0; i < a.length; i++) {
			if (argMin == -1 || a[i] < a[argMin]) {
				argSecondMin = argMin;
				argMin = i;
			} else if (argSecondMin == -1 || a[i] < a[argSecondMin]) {
				argSecondMin = i;
			}
		}
		return argSecondMin;
	}
	
	/***
	 * a[i] = min a となる最大のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int lastArgMin(int[] a) {
		int ret = a.length-1;
		for (int i = a.length-1; i >= 0; --i) {
			if (a[i] < a[ret])
				ret = i;
		}
		return ret;
	}
	
	
	
	/***
	 * a[i] = max a となる最大のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int lastArgMax(int[] a) {
		int ret = a.length-1;
		for (int i = a.length-1; i >= 0; --i) {
			if (a[i] > a[ret])
				ret = i;
		}
		return ret;
	}
	
	
	/***
	 * a[i] = max a となる最大のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int lastArgMax(long[] a) {
		int ret = a.length-1;
		for (int i = a.length-1; i >= 0; --i) {
			if (a[i] > a[ret])
				ret = i;
		}
		return ret;
	}
	
	
	/***
	 * a[i] = max a となる最大のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int lastArgMax(double[] a) {
		int ret = a.length-1;
		for (int i = a.length-1; i >= 0; --i) {
			if (a[i] > a[ret])
				ret = i;
		}
		return ret;
	}
	
	/***
	 * a[i] = max a となる最小のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int argMax(long[] a) {
		int ret = 0;
		for (int i = 0; i < a.length; ++i) {
			if (a[i] > a[ret])
				ret = i;
		}
		return ret;
	}

	/***
	 * a[i] = max a となる最小のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int argMax(double[] a) {
		int ret = 0;
		for (int i = 0; i < a.length; ++i) {
			if (a[i] > a[ret])
				ret = i;
		}
		return ret;
	}

	/***
	 * a[i] = min a となる最小のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int argMin(int[] a) {
		int ret = 0;
		for (int i = 0; i < a.length; ++i) {
			if (a[i] < a[ret])
				ret = i;
		}
		return ret;
	}

	/***
	 * a[i] = min a となる最小のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int argMin(long[] a) {
		int ret = 0;
		for (int i = 0; i < a.length; ++i) {
			if (a[i] < a[ret])
				ret = i;
		}
		return ret;
	}

	/***
	 * a[i] = min a となる最小のiを返す。
	 * 
	 * @param a
	 * @return
	 */
	public static int argMin(double[] a) {
		int ret = 0;
		for (int i = 0; i < a.length; ++i) {
			if (a[i] < a[ret])
				ret = i;
		}
		return ret;
	}




	/***
	 * while (s <= t && f.test(s)) ++s; return s;
	 * 
	 * @param i
	 * @param indices
	 * @param f
	 * @return
	 */
	public static int maxIncrement(int s, int t, Predicate<Integer> f) {
		while (s <= t && f.test(s))
			++s;
		return s;
	}

	/***
	 * [s, t] while (t >= s && f.test(t)) --t;
	 * 
	 * @param i
	 * @param indices
	 * @param f
	 * @return
	 */
	public static int maxDecrement(int s, int t, Predicate<Integer> f) {
		while (t >= s && f.test(t)) {
			--t;
		}
		return t;
	}

	/***
	 * b = [a[shift], a[shift+1],.., a[a.length-1], a[0], ..a[shift-1]] となる配列を返す。
	 * shift < 0 でも動く
	 * 
	 * @param shift
	 * @param a
	 * @return
	 */
	/**
	 * 配列 a を左に shift 個インプレースで回転する。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param shift 回転数 (負の値も指定可能)
	 */
	// 未テスト
	public static void rotateLeftInplace(int[] a, int shift) {
		if (a.length == 0 || shift % a.length == 0) return;
		int k = (shift % a.length + a.length) % a.length;
		reverse(a, 0, k);
		reverse(a, k, a.length);
		reverse(a, 0, a.length);
	}
	
	
	/***
	 * b = [a[shift], a[shift+1],.., a[a.length-1], a[0], ..a[shift-1]] となる配列を返す。
	 * shift < 0 でも動く
	 * 
	 * @param shift
	 * @param a
	 * @return
	 */
	/**
	 * 配列 a を左に shift 個インプレースで回転する。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param shift 回転数 (負の値も指定可能)
	 */
	// 未テスト
	public static <T> void rotateLeftInplace(T[] a, int shift) {
		if (a.length == 0 || shift % a.length == 0) return;
		int k = (shift % a.length + a.length) % a.length;
		reverse(a, 0, k);
		reverse(a, k, a.length);
		reverse(a, 0, a.length);
	}
	
	public static <T> void rotateLeftInplace(T[] a, int start, int end, int shift) {
		if (start < 0 || end > a.length) throw new AssertionError();
		int n = end - start;
		if (n == 0 || shift % n == 0) return;
		int k = (shift % n + n) % n;
		reverse(a, start, start + k);
		reverse(a, start + k, end);
		reverse(a, start, end);
	}
	
	public static void rotateLeftInplace(int[] a, int start, int end, int shift) {
		if (start < 0 || end > a.length) throw new AssertionError();
		int n = end - start;
		if (n == 0 || shift % n == 0) return;
		int k = (shift % n + n) % n;
		reverse(a, start, start + k);
		reverse(a, start + k, end);
		reverse(a, start, end);
	}
	
	public static void rotateLeftInplace(long[] a, int start, int end, int shift) {
		if (start < 0 || end > a.length) throw new AssertionError();
		int n = end - start;
		if (n == 0 || shift % n == 0) return;
		int k = (shift % n + n) % n;
		reverse(a, start, start + k);
		reverse(a, start + k, end);
		reverse(a, start, end);
	}
	
	
	public static void rotateLeftInplace(char[] a, int start, int end, int shift) {
		if (start < 0 || end > a.length) throw new AssertionError();
		int n = end - start;
		if (n == 0 || shift % n == 0) return;
		int k = (shift % n + n) % n;
		reverse(a, start, start + k);
		reverse(a, start + k, end);
		reverse(a, start, end);
	}
	
	public static <T> void rotateColumnUpInplace(T[][] a, int col, int start, int end, int shift) {
		ArrayUtils2D.rotateColumnUpInplace(a, col, start, end, shift);
	}

	public static <T> void reverseColumn(T[][] a, int col, int start, int end) {
		ArrayUtils2D.reverseColumn(a, col, start, end);
	}
	
	public static void rotateColumnUpInplace(int[][] a, int col, int start, int end, int shift) {
		ArrayUtils2D.rotateColumnUpInplace(a, col, start, end, shift);
	}

	public static <T> void reverseColumn(int[][] a, int column, int start, int end) {
		ArrayUtils2D.reverseColumn(a, column, start, end);
	}
	
	
	public static void rotateColumnUpInplace(char[][] a, int column, int startInclusive, int endExclusive, int shift) {
		ArrayUtils2D.rotateColumnUpInplace(a, column, startInclusive, endExclusive, shift);
	}

	public static <T> void reverseColumn(char[][] a, int column, int start, int end) {
		ArrayUtils2D.reverseColumn(a, column, start, end);
	}
	
	public static char[] getColumn(char[][] a, int column) {
		return ArrayUtils2D.getColumn(a, column);
	}
	
	public static int[] getColumn(int[][] a, int column) {
		return ArrayUtils2D.getColumn(a, column);
	}
	
	public static long[] getColumn(long[][] a, int column) {
		return ArrayUtils2D.getColumn(a, column);
	}
	
	public static double[] getColumn(double[][] a, int column) {
		return ArrayUtils2D.getColumn(a, column);
	}
	
	/**
	 * 配列 a を左に shift 個インプレースで回転する。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param shift 回転数 (負の値も指定可能)
	 */
	// 未テスト
	public static void rotateLeftInplace(long[] a, int shift) {
		if (a.length == 0 || shift % a.length == 0) return;
		int k = (shift % a.length + a.length) % a.length;
		reverse(a, 0, k);
		reverse(a, k, a.length);
		reverse(a, 0, a.length);
	}
	
	/**
	 * 配列 a を左に shift 個インプレースで回転する。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @param shift 回転数 (負の値も指定可能)
	 */
	// 未テスト
	public static void rotateLeftInplace(char[] a, int shift) {
		if (a.length == 0 || shift % a.length == 0) return;
		int k = (shift % a.length + a.length) % a.length;
		reverse(a, 0, k);
		reverse(a, k, a.length);
		reverse(a, 0, a.length);
	}


	public static int[] rotateLeft(int[] a, int shift) {
		shift = shift % a.length;
		if (shift < 0)
			shift += a.length;
		int[] b = new int[a.length];
		for (int i = 0; i < a.length; ++i) {
			b[i] = a[(i + shift) % a.length];
		}
		return b;
	}

	
	
	/***
	 * b = [a[shift], a[shift+1],.., a[a.length-1], a[0], ..a[shift-1]] となる配列を返す。
	 * shift < 0 でも動く
	 * 
	 * @param shift
	 * @param a
	 * @return
	 */
	public static long[] rotateLeft(long[] a, int shift) {
		shift = shift % a.length;
		if (shift < 0)
			shift += a.length;
		long[] b = new long[a.length];
		for (int i = 0; i < a.length; ++i) {
			b[i] = a[(i + shift) % a.length];
		}
		return b;
	}
	
	
	/***
	 * rotateLeft(a, -shift)
	 * 
	 * @param shift
	 * @param a
	 * @return
	 */
	public static int[] rotateRight(int[] a, int shift) {
		return rotateLeft(a, -shift);
	}
	
	/***
	 * b = [a[shift], a[shift+1],.., a[a.length-1], a[0], ..a[shift-1]] となる配列を返す。
	 * shift < 0 でも動く
	 * 
	 * @param shift
	 * @param a
	 * @return
	 */
	public static char[] rotateLeft(char[] a, int shift) {
		shift = shift % a.length;
		if (shift < 0)
			shift += a.length;
		char[] b = new char[a.length];
		for (int i = 0; i < a.length; ++i) {
			b[i] = a[(i + shift) % a.length];
		}
		return b;
	}
	
	/**
	 * 位置 deletePos の要素 v を削除して連結した後、位置 insertPos に v を挿入する
	 * @param a
	 * @param deletePos
	 * @param insertPos
	 */
	public static void movePosInplace(int[] a, int deletePos, int insertPos) {
	    int v = a[deletePos];
	    if (deletePos < insertPos) {
	        System.arraycopy(a, deletePos + 1, a, deletePos, insertPos - deletePos);
	    } else if (deletePos > insertPos) {
	        System.arraycopy(a, insertPos, a, insertPos + 1, deletePos - insertPos);
	    }
	    a[insertPos] = v;
	}
	
	
	/**
	 * 位置 deletePos の要素 v を削除して連結した後、位置 insertPos に v を挿入する
	 * @param a
	 * @param deletePos
	 * @param insertPos
	 */
	public static int[] movePos(int[] a, int deletePos, int insertPos) {
		int[] ret = a.clone();
		movePosInplace(ret, deletePos, insertPos);
		return ret;
	}
	
	/**
	 * 位置 deletePos の要素 v を削除して連結した後、位置 insertPos に v を挿入する
	 * @param a
	 * @param deletePos
	 * @param insertPos
	 */
	public static <T> T[] movePos(T[] a, int deletePos, int insertPos) {
		T[] ret = a.clone();
		movePosInplace(ret, deletePos, insertPos);
		return ret;
	}
	
	/**
	 * 位置 deletePos の要素 v を削除して連結した後、位置 insertPos に v を挿入する
	 * @param <T>
	 * @param a
	 * @param deletePos
	 * @param insertPos
	 */
	public static <T> void movePosInplace(T[] a, int deletePos, int insertPos) {
		var v = a[deletePos];
	    if (deletePos < insertPos) {
	        System.arraycopy(a, deletePos + 1, a, deletePos, insertPos - deletePos);
	    } else if (deletePos > insertPos) {
	        System.arraycopy(a, insertPos, a, insertPos + 1, deletePos - insertPos);
	    }
	    a[insertPos] = v;
	}
	
	/**
	 * movePos(a, delPos, insertPos) = b のときの
	 * [delPos, insertPos] を返す。
	 * 存在しないときは null
	 * @param a
	 * @param b
	 * @return
	 */
	public static int[] restoreMovePos(int[] a, int[] b) {
		if (a.length != b.length) return null;
	    int n = a.length;
	    int l = 0;
	    int r = n - 1;
	    while (l < n && a[l] == b[l]) l++;
	    if (l == n) return new int[] {0, 0};
	    while (a[r] == b[r]) r--;
	    // a[l] a[l+1] ... a[k]
	    // a[l+1] ... a[k] a[l]
	    // a = {1, 2, 3, 2};
	    // b = {2, 1, 2, 3};
	    // のようなケースがあるので、a[l+1] == b[l] だけでは移動方向を判定できない
	    for (int i = l + 1; i < n; i++) {
	        if (b[i - 1] != a[i]) break;
	        if (i >= r && b[i] == a[l]) {
	            return new int[] {l, i};
	        }
	    }
	    for (int i = r - 1; i >= 0; i--) {
	        if (b[i + 1] != a[i]) break;
	        if (i <= l && b[i] == a[r]) {
	            return new int[] {r, i};
	        }
	    }

	    return null;
	}
	
	public static double max(double[] a) {
		double ret = Double.NEGATIVE_INFINITY;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a[start, end) の最大値を返す。
	 * 空の区間 (start >= end) のときは Double.NEGATIVE_INFINITY を返す。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 * @return a[start, end) の最大値
	 */
	// 未テスト
	public static double max(double[] a, int start, int end) {
		double ret = Double.NEGATIVE_INFINITY;
		for (int i = start; i < end; ++i) {
			ret = Math.max(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a の最小値を返す。
	 * 空の配列のときは Double.POSITIVE_INFINITY を返す。
	 * 計算量: O(N)
	 *
	 * @param a 配列
	 * @return a の最小値
	 */
	// 未テスト
	public static double min(double[] a) {
		double ret = Double.POSITIVE_INFINITY;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.min(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a[start, end) の最小値を返す。
	 * 空の区間 (start >= end) のときは Double.POSITIVE_INFINITY を返す。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 * @return a[start, end) の最小値
	 */
	// 未テスト
	public static double min(double[] a, int start, int end) {
		double ret = Double.POSITIVE_INFINITY;
		for (int i = start; i < end; ++i) {
			ret = Math.min(ret, a[i]);
		}
		return ret;
	}
	
	/**
	 * 空のときはInteger.MAX_VALUE
	 * @param a
	 * @return
	 */
	public static int min(int[] a) {
		int ret = Integer.MAX_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.min(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a[start, end) の最小値を返す。
	 * 空の区間 (start >= end) のときは Integer.MAX_VALUE を返す。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 * @return a[start, end) の最小値
	 */
	// 未テスト
	public static int min(int[] a, int start, int end) {
		int ret = Integer.MAX_VALUE;
		for (int i = start; i < end; ++i) {
			ret = Math.min(ret, a[i]);
		}
		return ret;
	}

	public static long max(long[] a) {
		long ret = Long.MIN_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a[start, end) の最大値を返す。
	 * 空の区間 (start >= end) のときは Long.MIN_VALUE を返す。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 * @return a[start, end) の最大値
	 */
	// 未テスト
	public static long max(long[] a, int start, int end) {
		long ret = Long.MIN_VALUE;
		for (int i = start; i < end; ++i) {
			ret = Math.max(ret, a[i]);
		}
		return ret;
	}

	public static long max(long[][] a) {
		return ArrayUtils2D.max(a);
	}

	public static int max(int[][] a) {
		return ArrayUtils2D.max(a);
	}

	public static int max(int[][][] a) {
		int ret = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, max(a[i]));
		}
		return ret;
	}

	public static int max(int[][][][] a) {
		int ret = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, max(a[i]));
		}
		return ret;
	}
	

	public static long max(long[][][] a) {
		long ret = Long.MIN_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, max(a[i]));
		}
		return ret;
	}

	public static long max(long[][][][] a) {
		long ret = Long.MIN_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, max(a[i]));
		}
		return ret;
	}

	public static int max(int... a) {
		int ret = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.max(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a[start, end) の最大値を返す。
	 * 空の区間 (start >= end) のときは Integer.MIN_VALUE を返す。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 * @return a[start, end) の最大値
	 */
	// 未テスト
	public static int max(int[] a, int start, int end) {
		int ret = Integer.MIN_VALUE;
		for (int i = start; i < end; ++i) {
			ret = Math.max(ret, a[i]);
		}
		return ret;
	}

	public static long min(long... a) {
		long ret = Long.MAX_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.min(ret, a[i]);
		}
		return ret;
	}

	/**
	 * a[start, end) の最小値を返す。
	 * 空の区間 (start >= end) のときは Long.MAX_VALUE を返す。
	 * 計算量: O(end - start)
	 *
	 * @param a 配列
	 * @param start 開始インデックス（包含）
	 * @param end 終了インデックス（排他）
	 * @return a[start, end) の最小値
	 */
	// 未テスト
	public static long min(long[] a, int start, int end) {
		long ret = Long.MAX_VALUE;
		for (int i = start; i < end; ++i) {
			ret = Math.min(ret, a[i]);
		}
		return ret;
	}

	
	public static long min(long[][] a) {
		return ArrayUtils2D.min(a);
	}

	public static int min(int[][] a) {
		return ArrayUtils2D.min(a);
	}
	
	public static int min(int[][][] a) {
		int ret = Integer.MAX_VALUE;
		for (int i = 0; i < a.length; ++i) {
			ret = Math.min(ret, min(a[i]));
		}
		return ret;
	}


	/**
	 * (a[i], b[i])の辞書順でソート
	 * @param a
	 * @param b
	 */
	public static void sort(int[] a, int[] b) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, (i,j)->Arrays.compare(new int[] {a[i],b[i]}, new int[]{a[j], b[j]}));
		int[] na = new int[a.length];
		int[] nb = new int[b.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
		}
	}
	
	
	/**
	 * (a[i], b[i], c[i], d[i])の辞書順でソート
	 * @param a
	 * @param b
	 */
	public static void sort(int[] a, int[] b, int[] c, int[] d) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, (i,j)->Arrays.compare(new int[] {a[i], b[i], c[i], d[i]}, new int[]{a[j], b[j], c[j], d[j]}));
		int[] na = new int[a.length];
		int[] nb = new int[b.length];
		int[] nc = new int[c.length];
		int[] nd = new int[d.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
			nc[i] = c[id[i]];
			nd[i] = d[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
			c[i] = nc[i];
			d[i] = nd[i];
		}
	}
	
	/**
	 * (a[i], b[i], c[i])の辞書順でソート
	 * @param a
	 * @param b
	 */
	public static void sort(int[] a, int[] b, int[] c) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, (i,j)->Arrays.compare(new int[] {a[i], b[i], c[i]}, new int[]{a[j], b[j], c[j]}));
		int[] na = new int[a.length];
		int[] nb = new int[b.length];
		int[] nc = new int[c.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
			nc[i] = c[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
			c[i] = nc[i];
		}
	}

	
	/**
	 * (a[i], b[i])の辞書順でソート
	 * @param a
	 * @param b
	 */
	void _sort(long[] a, long[] b) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, (i,j)->Arrays.compare(new long[] {a[i],b[i]}, new long[]{a[j], b[j]}));
		long[] na = new long[a.length];
		long[] nb = new long[b.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
		}
	}
	
	/**
	 */
	public static void sort(long[] a, long[] b) {
		//https://atcoder.jp/contests/abc344/submissions/72456625
		//Arrays.sort(id, (i,j)->Arrays.compare(new long[] {a[i],b[i]}, new long[]{a[j], b[j]}));だとめっちゃ遅い
		sortByKeyStable(b, a);
		sortByKeyStable(a, b);
	}
	
	/**
	 * https://atcoder.jp/contests/abc344/submissions/72456625
	 * @param keys
	 * @param values
	 */
	public static void sortByKeyStable(long[] keys, long[] values) {
	    if(keys.length!=values.length)throw new AssertionError();
		int n = keys.length;
	    long[] nkeys = new long[n];
	    long[] nvalues = new long[n];

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 64; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 56) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        }
	        var tmpArray = keys;
			keys = nkeys;
			nkeys = tmpArray;
	        var tmpArray2 = values;
			values = nvalues;
			nvalues = tmpArray2;
	    }
	}
	
	/**
	 * https://atcoder.jp/contests/abc344/submissions/72456625
	 * @param keys
	 * @param values
	 */
	public static void rsortByKeyStable(long[] keys, long[] values) {
	    if(keys.length!=values.length)throw new AssertionError();
		int n = keys.length;
	    long[] nkeys = new long[n];
	    long[] nvalues = new long[n];

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 64; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 56) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = B-2; i >=0; i--) cnt[i] += cnt[i + 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = B-2; i >=0; i--) cnt[i] += cnt[i + 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        }
	        var tmpArray = keys;
			keys = nkeys;
			nkeys = tmpArray;
	        var tmpArray2 = values;
			values = nvalues;
			nvalues = tmpArray2;
	    }
	}
	
	
	
	
	/**
	 * @param keys
	 * @param values
	 */
	public static void rsortByKeyStable(int[] keys, int[] values) {
	    if(keys.length!=values.length)throw new AssertionError();
		int n = keys.length;
	    int[] nkeys = new int[n];
	    int[] nvalues = new int[n];

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 32; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 24) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = B-2; i >=0; i--) cnt[i] += cnt[i + 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = B-2; i >=0; i--) cnt[i] += cnt[i + 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        }
	        var tmpArray = keys;
			keys = nkeys;
			nkeys = tmpArray;
	        var tmpArray2 = values;
			values = nvalues;
			nvalues = tmpArray2;
	    }
	}

	
	/**
	 * https://atcoder.jp/contests/abc344/submissions/72456625
	 * @param keys
	 * @param values
	 */
	public static void sortByKeyStable(int[] keys, long[] values) {
	    if(keys.length!=values.length)throw new AssertionError();
		int n = keys.length;
	    int[] nkeys = new int[n];
	    long[] nvalues = new long[n];

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 32; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 24) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        }
	        var tmpArray = keys;
			keys = nkeys;
			nkeys = tmpArray;
	        var tmpArray2 = values;
			values = nvalues;
			nvalues = tmpArray2;
	    }
	}

	
	
	public static void sortByKeyStable(int[] keys, int[] values) {
	    if(keys.length!=values.length)throw new AssertionError();
		int n = keys.length;
	    int[] nkeys = new int[n];
	    int[] nvalues = new int[n];

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 32; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 24) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        }
	        var tmpArray = keys;
			keys = nkeys;
			nkeys = tmpArray;
	        var tmpArray2 = values;
			values = nvalues;
			nvalues = tmpArray2;
	    }
	}

	
	/**
	 * https://atcoder.jp/contests/abc344/submissions/72456625
	 * @param keys
	 * @param values
	 */
	public static void sortByKeyStable(long[] keys, int[] values) {
	    if(keys.length!=values.length)throw new AssertionError();
		int n = keys.length;
	    long[] nkeys = new long[n];
	    int[] nvalues = new int[n];

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 64; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 56) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask) ^ 128;
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int b = (int) ((keys[i] >>> shift) & mask);
	                nkeys[--cnt[b]] = keys[i];
	                nvalues[cnt[b]] = values[i];
	            }
	        }
	        var tmpArray = keys;
			keys = nkeys;
			nkeys = tmpArray;
	        var tmpArray2 = values;
			values = nvalues;
			nvalues = tmpArray2;
	    }
	}
	
	
	public static void rsort(int[] a) {
		Arrays.sort(a);
		reverse(a);
	}
	
	public static void rsort(long[] a) {
		Arrays.sort(a);
		reverse(a);
	}
	
	public static void rsort(double[] a) {
		Arrays.sort(a);
		reverse(a);
	}
	
	public static void rsort(char[] a) {
		Arrays.sort(a);
		reverse(a);
	}
	
	/**
	 * a[k] に昇順で k 番目の要素が来るように並び替える。
	 * <p>実行後は以下を満たす。
	 * <ul>
	 *   <li>{@code a[k]} は配列全体を昇順にソートしたときの k 番目の要素である。</li>
	 *   <li>すべての {@code i < k} に対して {@code a[i] <= a[k]}。</li>
	 *   <li>すべての {@code i > k} に対して {@code a[i] >= a[k]}。</li>
	 * </ul>
	 * 平均 O(N)
	 * @param a
	 * @param k
	 */
	public static void nthElement(int[] a, int k) {
		if (k < 0 || k >= a.length) return;
		int l = 0, r = a.length;
		Random rnd = new Random();
		while (r - l > 1) {
			int pivotIdx = l + rnd.nextInt(r - l);
			int pivot = a[pivotIdx];
			swap(pivotIdx, r - 1, a);
			int i = l;
			for (int j = l; j < r - 1; j++) {
				// [l, i) < pivot, [i, j) >= pivot
				if (a[j] < pivot) {
					swap(i++, j, a);
				}
			}
			swap(i, r - 1, a);
			// [l, i) < pivot, a[i] == pivot, (i, r) >= pivot
			if (i == k) return;
			if (i < k) l = i + 1;
			else r = i;
		}
	}

	/**
	 * a[k] に指定された比較関数 cmp に従って昇順で k 番目の要素が来るように並び替える。
	 * 平均 O(N)
	 *
	 * @param <T> 要素の型
	 * @param a 配列
	 * @param k 0-indexed のインデックス
	 * @param cmp 比較関数
	 */
	public static <T> void nthElement(T[] a, int k, Comparator<? super T> cmp) {
		if (k < 0 || k >= a.length) return;
		int l = 0, r = a.length;
		java.util.concurrent.ThreadLocalRandom rnd = java.util.concurrent.ThreadLocalRandom.current();
		while (r - l > 1) {
			int pivotIdx = l + rnd.nextInt(r - l);
			T pivot = a[pivotIdx];
			swap(pivotIdx, r - 1, a);
			int i = l;
			for (int j = l; j < r - 1; j++) {
				if (cmp.compare(a[j], pivot) < 0) {
					swap(i++, j, a);
				}
			}
			swap(i, r - 1, a);
			if (i == k) return;
			if (i < k) l = i + 1;
			else r = i;
		}
	}
	
	/**
	 * a[k] に指定された比較関数 cmp に従って昇順で k 番目の要素が来るように並び替える。
	 * 平均 O(N)
	 *
	 * @param <T> 要素の型
	 * @param a 配列
	 * @param k 0-indexed のインデックス
	 * @param cmp 比較関数
	 */
	public static void nthElement(int[] a, int k, IntComparator cmp) {
		if (k < 0 || k >= a.length) return;
		int l = 0, r = a.length;
		java.util.concurrent.ThreadLocalRandom rnd = java.util.concurrent.ThreadLocalRandom.current();
		while (r - l > 1) {
			int pivotIdx = l + rnd.nextInt(r - l);
			int pivot = a[pivotIdx];
			swap(pivotIdx, r - 1, a);
			int i = l;
			for (int j = l; j < r - 1; j++) {
				if (cmp.compare(a[j], pivot) < 0) {
					swap(i++, j, a);
				}
			}
			swap(i, r - 1, a);
			if (i == k) return;
			if (i < k) l = i + 1;
			else r = i;
		}
	}
	
	/**
	 * a[k] に昇順で k 番目の要素が来るように並び替える。
	 * <p>実行後は以下を満たす。
	 * <ul>
	 *   <li>{@code a[k]} は配列全体を昇順にソートしたときの k 番目の要素である。</li>
	 *   <li>すべての {@code i < k} に対して {@code a[i] <= a[k]}</li>
	 *   <li>すべての {@code i > k} に対して {@code a[i] >= a[k]}</li>
	 * </ul>
	 * 平均 O(N)
	 * @param a
	 * @param k
	 */
	public static void nthElement(long[] a, int k) {
		if (k < 0 || k >= a.length) return;
		int l = 0, r = a.length;
		Random rnd = new Random();
		while (r - l > 1) {
			int pivotIdx = l + rnd.nextInt(r - l);
			long pivot = a[pivotIdx];
			swap(pivotIdx, r - 1, a);
			int i = l;
			for (int j = l; j < r - 1; j++) {
				// [l, i) < pivot, [i, j) >= pivot
				if (a[j] < pivot) {
					swap(i++, j, a);
				}
			}
			swap(i, r - 1, a);
			// [l, i) < pivot, a[i] == pivot, (i, r) >= pivot
			if (i == k) return;
			if (i < k) l = i + 1;
			else r = i;
		}
	}

	/**
	 * a[0...k] に上位 k + 1 個の要素が並ぶようにする。
	 * 平均 O(N)
	 * @param a
	 * @param k 0-indexed のインデックス
	 */
	public static void topK(int[] a, int k) {
		if (k < 0 || k >= a.length) return;
		int l = 0, r = a.length;
		Random rnd = new Random();
		while (r - l > 1) {
			int pivotIdx = l + rnd.nextInt(r - l);
			int pivot = a[pivotIdx];
			swap(pivotIdx, r - 1, a);
			int i = l;
			for (int j = l; j < r - 1; j++) {
				// [l, i) > pivot, [i, j) <= pivot
				if (a[j] > pivot) {
					swap(i++, j, a);
				}
			}
			swap(i, r - 1, a);
			// [l, i) > pivot, a[i] == pivot, (i, r) <= pivot
			if (i == k) return;
			if (i < k) l = i + 1;
			else r = i;
		}
	}

	/**
	 * a[0...k] に上位 k + 1 個の要素が並ぶようにする。
	 * 平均 O(N)
	 * @param a
	 * @param k 0-indexed のインデックス
	 */
	public static void topK(long[] a, int k) {
		if (k < 0 || k >= a.length) return;
		int l = 0, r = a.length;
		Random rnd = new Random();
		while (r - l > 1) {
			int pivotIdx = l + rnd.nextInt(r - l);
			long pivot = a[pivotIdx];
			swap(pivotIdx, r - 1, a);
			int i = l;
			for (int j = l; j < r - 1; j++) {
				// [l, i) > pivot, [i, j) <= pivot
				if (a[j] > pivot) {
					swap(i++, j, a);
				}
			}
			swap(i, r - 1, a);
			// [l, i) > pivot, a[i] == pivot, (i, r) <= pivot
			if (i == k) return;
			if (i < k) l = i + 1;
			else r = i;
		}
	}

	/**
	 * Arrays.comapreでソート
	 */
	public static void sort(int[][] a) {
		ArrayUtils2D.sort(a);
	}

	/**
	 * Arrays.comapreでソート
	 * https://hos.ac/blog/#blog0002
	 */
	public static void sort(char[][] a) {
		ArrayUtils2D.sort(a);
	}
	
	/**
	 * Arrays.comapreでソート
	 */
	public static void sort(long[][] a) {
		ArrayUtils2D.sort(a);
	}
	
	/**
	 * Arrays.comapreでソート
	 */
	public static void sort(double[][] a) {
		ArrayUtils2D.sort(a);
	}
	
	/**
	 * -Arrays.comapreでソート
	 */
	public static void rsort(int[][] a) {
		ArrayUtils2D.rsort(a);
	}
	
	/**
	 * -Arrays.comapreでソート
	 */
	public static void rsort(long[][] a) {
		ArrayUtils2D.rsort(a);
	}
	
	/**
	 * -Arrays.comapreでソート
	 */
	public static void rsort(double[][] a) {
		ArrayUtils2D.rsort(a);
	}
	
	/**
	 * -Arrays.comapreでソート
	 */
	public static void rsort(char[][] a) {
		ArrayUtils2D.rsort(a);
	}
	

	/**
	 * cmpは添え字i,jを受け取り(a[i],b[i]),(a[j],b[j])の比較結果を返す関数を渡す。、
	 * @param a
	 * @param b
	 * @param cmp
	 */
	public static void sort(int[] a, int[] b, Comparator<Integer> cmp) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, cmp);
		int[] na = new int[a.length];
		int[] nb = new int[b.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
		}
	}
	
	/**
	 * cmpは添え字i,jを受け取り(a[i],b[i],c[i]),(a[j],b[j],c[j])の比較結果を返す関数を渡す。
	 * @param a
	 * @param b
	 * @param cmp
	 */
	public static void sort(int[] a, int[] b, long[]c, Comparator<Integer> cmp) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, cmp);
		int[] na = new int[a.length];
		int[] nb = new int[b.length];
		long[] nc=new long[c.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
			nc[i] = c[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
			c[i] = nc[i];
		}
	}


	public static void sort(long[] a, long[] b, Comparator<Integer> cmp) {
		Integer[] id = new Integer[a.length];
		Arrays.setAll(id, i -> i);
		Arrays.sort(id, cmp);
		long[] na = new long[a.length];
		long[] nb = new long[b.length];
		for (int i = 0; i < a.length; ++i) {
			na[i] = a[id[i]];
			nb[i] = b[id[i]];
		}
		for (int i = 0; i < a.length; ++i) {
			a[i] = na[i];
			b[i] = nb[i];
		}
	}

	/***
	 * c[i] = a[i] + b[i] とする配列 c を返す。
	 * 
	 * @param a
	 * @param b
	 * @return
	 */
	public static int[] add(int[] a, int[] b) {
		if (a.length != b.length)
			throw new AssertionError();
		int[] c = new int[a.length];
		for (int i = 0; i < a.length; ++i) {
			c[i] = a[i] + b[i];
		}
		return c;
	}

	/***
	 * 各行の長さが同じでない場合非対応
	 */
	public static char[][] transpose(char[][] a) {
		return ArrayUtils2D.transpose(a);
	}

	/***
	 * 各行の長さが同じでない場合非対応
	 */
	public static int[][] transpose(int[][] a) {
		return ArrayUtils2D.transpose(a);
	}

	/***
	 * 各行の長さが同じでない場合非対応
	 */
	public static long[][] transpose(long[][] a) {
		return ArrayUtils2D.transpose(a);
	}

	public static long[] modAdd(long[] a, long[] b, long mod) {
		if (a.length != b.length)
			throw new AssertionError();
		long[] c = new long[a.length];
		for (int i = 0; i < a.length; ++i) {
			c[i] = a[i] + b[i];
			if (c[i] >= mod)
				c[i] -= mod;
		}
		return c;
	}

	public static long[] modMul(long[] a, long scalar, long mod) {
		long[] b = new long[a.length];
		for (int i = 0; i < a.length; ++i) {
			b[i] = a[i] * scalar % mod;
		}
		return b;
	}

	public static long[] modSub(long[] a, long[] b, long mod) {
		if (a.length != b.length)
			throw new AssertionError();
		long[] c = new long[a.length];
		for (int i = 0; i < a.length; ++i) {
			c[i] = a[i] - b[i];
			if (c[i] < 0)
				c[i] += mod;
		}
		return c;
	}

	/**
	 * 0,1,..,n-1からなるランダムな順列
	 * 
	 * @param n
	 * @return
	 */
	public static int[] randomPermutation(int n) {
		return randomPermutation(n, new Random());
	}

	/**
	 * 0,1,..,n-1からなるランダムな順列
	 *
	 * @param n
	 * @param rnd 乱数生成器
	 * @return
	 */
	public static int[] randomPermutation(int n, Random rnd) {
		if (rnd == null) rnd = new Random();
		int[] a = new int[n];
		Arrays.setAll(a, i -> i);
		for (int i = 0; i < n; i++) {
			int j = rnd.nextInt(i, n);
			ArrayUtils.swap(i, j, a);
		}
		return a;
	}

	/**
	 * {0,1,...,n-1} の k 要素部分集合を一様に選び、昇順の配列として返す。
	 * 各反復 j = n-k,...,n-1 で [0,j] から一様に選び、既選択値なら j を追加する。
	 * 計算量: O(k) 期待時間、O(k) 空間
	 *
	 * @param n 上限
	 * @param k 選択する要素数
	 * @param rnd 乱数生成器
	 * @return 相異なる k 個の整数からなる昇順配列
	 * @throws IllegalArgumentException n < 0 または k < 0 または k > n
	 */
	// 未テスト
	public static int[] randomSampleFloyd(int n, int k, Random rnd) {
		if (n < 0 || k < 0 || k > n) throw new IllegalArgumentException();
		if (rnd == null) rnd = new Random();
		java.util.HashSet<Integer> selected = new java.util.HashSet<>(Math.max(16, (int) (k / 0.75f) + 1));
		for (int j = n - k; j < n; j++) {
			int t = rnd.nextInt(j + 1);
			if (!selected.add(t)) selected.add(j);
		}
		int[] result = selected.stream().mapToInt(Integer::intValue).toArray();
		Arrays.sort(result);
		return result;
	}

	/**
	 * ret[i][j]=a[i*W+j];
	 *
	 * @param a
	 * @param H
	 * @param W
	 * @return
	 */
	public static int[][] reshape(int[] a, int H, int W) {
		if (a.length != H * W)
			throw new AssertionError();
		int[][] ret = new int[H][W];
		for (int i = 0; i < H; i++) {
			for (int j = 0; j < W; j++) {
				ret[i][j] = a[i * W + j];
			}
		}
		return ret;
	}
	
	/**
	 * ret[i][j]=a[i*W+j];
	 *
	 * @param a
	 * @param H
	 * @param W
	 * @return
	 */
	public static boolean[][] reshape(boolean[] a, int H, int W) {
		if (a.length != H * W)
			throw new AssertionError();
		boolean[][] ret = new boolean[H][W];
		for (int i = 0; i < H; i++) {
			for (int j = 0; j < W; j++) {
				ret[i][j] = a[i * W + j];
			}
		}
		return ret;
	}

	
	/**
	 * ret[i][j]=a[i*W+j];
	 *
	 * @param a
	 * @param H
	 * @param W
	 * @return
	 */
	public static long[][] reshape(long[] a, int H, int W) {
		if (a.length != H * W)
			throw new AssertionError();
		long[][] ret = new long[H][W];
		for (int i = 0; i < H; i++) {
			for (int j = 0; j < W; j++) {
				ret[i][j] = a[i * W + j];
			}
		}
		return ret;
	}

	/**
	 * a[i][j]=ret[i*W+j]; reshapeの逆関数
	 * 
	 * @param a
	 * @return
	 */
	public static int[] flatten(int[][] a) {
		return ArrayUtils2D.flatten(a);
	}

	
	public static int[] sortqInts(ArrayList<Integer> list) {
		int[]a=new int[list.size()];
		for (int i = 0; i < a.length; i++) {
			a[i]=list.get(i);
		}
		return sortq(a);
	}
	
	public static long[] sortqLongs(ArrayList<Long> list) {
		long[]a=new long[list.size()];
		for (int i = 0; i < a.length; i++) {
			a[i]=list.get(i);
		}
		return sortq(a);
	}
	
	public static void sortq(ArrayList<int[]>list) {
		Collections.sort(list, (x, y) -> Arrays.compare(x, y));
		int size = 0;
		for (int i = 0; i < list.size(); i++) {
			if (i != 0 && Arrays.equals(list.get(size - 1), list.get(i))) {
				continue;
			}
			list.set(size, list.get(i));
			size++;
		}
		while (list.size() > size)list.removeLast();
	}
	
	/**
	 * 自然順序で a を昇順に整列し、比較結果が 0 となる要素を1つにまとめた配列を返す。
	 * 時間計算量は O(n log n)、空間計算量は O(n)。
	 * @param a 入力配列
	 * @return 整列・重複除去後の配列
	 * 未テスト。
	 */
	public static <T extends Comparable<? super T>> T[] sortq(T[] a) {
		return sortq(a, Comparator.naturalOrder());
	}
	
	/**
	 * comp順序で a を昇順に整列し、比較結果が 0 となる要素を1つにまとめた配列を返す。
	 */
	public static <T> T[] sortq(T[] a, Comparator<T> comp) {
		if (a.length==0)return a.clone();
		T[] b=a.clone();
		Arrays.sort(b, comp);
		int pointer=1;
		for (int i = 1; i < b.length; i++) {
			if (comp.compare(b[pointer-1], b[i]) != 0) {
				b[pointer++]=b[i];
			}
		}
		return Arrays.copyOf(b, pointer);
	}
		
	public static int[] sortq(int[] a) {
		if(a.length==0)return new int[0];
		int[]b=a.clone();
		Arrays.sort(b);
		int pointer=1;
		for (int i = 1; i < b.length; i++) {
			if (b[pointer-1]!=b[i]) {
				b[pointer++]=b[i];
			}
		}
		return Arrays.copyOf(b, pointer);
	}
	
	public static long[] sortq(long[] a) {
		if(a.length == 0) return new long[0];
		long[]b=a.clone();
		Arrays.sort(b);
		int pointer=1;
		for (int i = 1; i < b.length; i++) {
			if (b[pointer-1]!=b[i]) {
				b[pointer++]=b[i];
			}
		}
		return Arrays.copyOf(b, pointer);
	}

	public record KV1 (long[] keys, long[] values){
	}
	public record KV2 (long[] keys, int[] values){
	}
	public record KV3 (int[] keys, int[] values){
	}
	
	/**
	 * keysでソートし、keysが同じ値のvaluesをopで畳み込む
	 * @param keys
	 * @param values
	 * @param op
	 * @return
	 */
	public static KV1 sortqFold(long[] keys, long[] values, LongBinaryOperator op) {
		if(keys.length != values.length) throw new AssertionError();
		if(keys.length==0) return new KV1(new long[0], new long[0]);
		int[]order=argSort(keys);
		long[] a=keys.clone();
		long[] b=values.clone();
		for (int i = 0; i < keys.length; i++) {
			a[i]=keys[order[i]];
			b[i]=values[order[i]];
		}
		int pointer=1;
		for (int i = 1; i < a.length; i++) {
			if (a[pointer-1]!=a[i]) {
				a[pointer]=a[i];
				b[pointer]=b[i];
				pointer++;
			} else {
				b[pointer-1]=op.applyAsLong(b[pointer-1], b[i]);
			}
		}
		a=Arrays.copyOf(a, pointer);
		b=Arrays.copyOf(b, pointer);
		return new KV1(a, b);
	}
	
	/**
	 * 指定された比較関数 comp に従って配列 a をソートする。
	 * すべての 0 <= i < j < a.length に対し、comp.compare(a[i], a[j]) <= 0 が成り立つように並び替える。
	 *
	 * 計算量: O(N log N)
	 *
	 * @param a ソート対象の配列
	 * @param comp 比較関数
	 */
	// 未テスト
	public static void sort(int[] a, IntComparator comp) {
		quickSort(a, 0, a.length - 1, comp);
	}
	
	/**
	 * 指定された比較関数 comp に従って配列 a の閉区間 [l, r] 内の要素をソートする。
	 * すべての l <= i < j <= r に対し、comp.compare(a[i], a[j]) <= 0 が成り立つように並び替える。
	 *
	 * 計算量: O((r - l + 1) log(r - l + 1))
	 *
	 * @param a ソート対象の配列
	 * @param l 開始インデックス（包含）
	 * @param r 終了インデックス（包含）
	 * @param comp 比較関数
	 */
	// 未テスト
	public static void sort(int[] a, int l, int r, IntComparator comp) {
		quickSort(a, l, r, comp);
	}

	private static void quickSort(int[] a, int l, int r, IntComparator comp) {
		while (l < r) {
			int pivot = a[(l + r) >>> 1];
			int i = l;
			int j = r;
			while (i <= j) {
				while (comp.compare(a[i], pivot) < 0) i++;
				while (comp.compare(a[j], pivot) > 0) j--;
				if (i <= j) {
					int tmp = a[i];
					a[i] = a[j];
					a[j] = tmp;
					i++; j--;
				}
			}
			if (j - l < r - i) {
				quickSort(a, l, j, comp);
				l = i;
			} else {
				quickSort(a, i, r, comp);
				r = j;
			}
		}
	}
	
	public static void sortByKeyUnstable(int[] keys, long[] values) {
	    quickSort(keys, values, 0, keys.length - 1);
	}
	
	public static void sortByKeyUnstable(long[] keys, int[] values) {
	    quickSort(keys, values, 0, keys.length - 1);
	}

	static void quickSort(int[] k, long[] v, int l, int r) {
	    while (l < r) {
	        int i = l, j = r;
	        long pivot = k[(l + r) >>> 1];
	        while (i <= j) {
	            while (k[i] < pivot) i++;
	            while (k[j] > pivot) j--;
	            if (i <= j) {
	                int tk = k[i]; k[i] = k[j]; k[j] = tk;
	                long tv = v[i]; v[i] = v[j]; v[j] = tv;
	                i++; j--;
	            }
	        }
	        if (j - l < r - i) {
	            quickSort(k, v, l, j);
	            l = i;
	        } else {
	            quickSort(k, v, i, r);
	            r = j;
	        }
	    }
	}

	
	static void quickSort(long[] k, int[] v, int l, int r) {
	    while (l < r) {
	        int i = l, j = r;
	        long pivot = k[(l + r) >>> 1];
	        while (i <= j) {
	            while (k[i] < pivot) i++;
	            while (k[j] > pivot) j--;
	            if (i <= j) {
	                long tk = k[i]; k[i] = k[j]; k[j] = tk;
	                int tv = v[i]; v[i] = v[j]; v[j] = tv;
	                i++; j--;
	            }
	        }
	        if (j - l < r - i) {
	            quickSort(k, v, l, j);
	            l = i;
	        } else {
	            quickSort(k, v, i, r);
	            r = j;
	        }
	    }
	}
	
	
	/**
	 * O(8n)
	 * @param keys
	 * @return
	 * https://atcoder.jp/contests/abc230/submissions/71986347
	 */
	public static int[] argSort(long[] keys) {
	    int n = keys.length;
	    int[] idx = new int[n];
	    int[] tmp = new int[n];

	    for (int i = 0; i < n; i++) idx[i] = i;

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 64; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 56) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[idx[i]] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int id = idx[i];
	                int b = (int) ((keys[id] >>> shift) & mask) ^ 128;
	                tmp[--cnt[b]] = id;
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[idx[i]] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int id = idx[i];
	                int b = (int) ((keys[id] >>> shift) & mask);
	                tmp[--cnt[b]] = id;
	            }
	        }

	        int[] swap = idx;
	        idx = tmp;
	        tmp = swap;
	    }
	    return idx;
	}


	
	public static int[] argSortByRadix(int[] keys) {
	    int n = keys.length;
	    int[] idx = new int[n];
	    int[] tmp = new int[n];

	    for (int i = 0; i < n; i++) idx[i] = i;

	    final int B = 256;
	    final int mask=B-1;
	    int[] cnt = new int[B];
	    for (int shift = 0; shift < 32; shift += 8) {
	        Arrays.fill(cnt, 0);
	        if (shift == 24) {
	            // 最上位 byte（符号対応）
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[idx[i]] >>> shift) & mask) ^ 128;
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int id = idx[i];
	                int b = (int) ((keys[id] >>> shift) & mask) ^ 128;
	                tmp[--cnt[b]] = id;
	            }
	        } else {
	            for (int i = 0; i < n; i++) {
	                int b = (int) ((keys[idx[i]] >>> shift) & mask);
	                cnt[b]++;
	            }
	            for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
	            for (int i = n - 1; i >= 0; i--) {
	                int id = idx[i];
	                int b = (int) ((keys[id] >>> shift) & mask);
	                tmp[--cnt[b]] = id;
	            }
	        }

	        int[] swap = idx;
	        idx = tmp;
	        tmp = swap;
	    }
	    return idx;
	}
	
	
	public static KV3 sortqFold(int[] keys, int[] values, IntBinaryOperator op) {
		if(keys.length != values.length) throw new AssertionError();
		if(keys.length==0) return new KV3(new int[0], new int[0]);
		int n=keys.length;
		int[] a=new int[n];
		int[] b=new int[n];
		int[]order=argSort(keys);
		for (int i = 0; i < n; i++) {
			a[i]=keys[order[i]];
			b[i]=values[order[i]];
		}
		int pointer=1;
		for (int i = 1; i < a.length; i++) {
			if (a[pointer-1]!=a[i]) {
				a[pointer]=a[i];
				b[pointer]=b[i];
				pointer++;
			} else {
				b[pointer-1]=op.applyAsInt(b[pointer-1], b[i]);
			}
		}
		a=Arrays.copyOf(a, pointer);
		b=Arrays.copyOf(b, pointer);
		return new KV3(a, b);
	}
	
	
	
	public static KV2 sortqFold(long[] keys, int[] values, IntBinaryOperator op) {
		if(keys.length != values.length) throw new AssertionError();
		if(keys.length==0) return new KV2(new long[0], new int[0]);
		int n=keys.length;
		long[] a=new long[n];
		int[] b=new int[n];
		int[]order=argSort(keys);
		for (int i = 0; i < n; i++) {
			a[i]=keys[order[i]];
			b[i]=values[order[i]];
		}
		int pointer=1;
		for (int i = 1; i < a.length; i++) {
			if (a[pointer-1]!=a[i]) {
				a[pointer]=a[i];
				b[pointer]=b[i];
				pointer++;
			} else {
				b[pointer-1]=op.applyAsInt(b[pointer-1], b[i]);
			}
		}
		a=Arrays.copyOf(a, pointer);
		b=Arrays.copyOf(b, pointer);
		return new KV2(a, b);
	}

	
	
	public static String[] sortq(String[] a) {
		return Arrays.stream(a).distinct().sorted().toArray(String[]::new);
	}

	public static char[][] sortq(char[][] a) {
		return ArrayUtils2D.sortq(a);
	}

	/**
	 * a[b[i]]が昇順に並ぶようなbを返す。a[i]=a[j]のときはi < jとなるようにする。
	 * @param a
	 * @return
	 */
	public static int[] argSort(int[] a) {
		int[][] x = new int[a.length][2];
		for (int i = 0; i < a.length; i++) {
			x[i][0] = a[i];
			x[i][1] = i;
		}
		Arrays.sort(x, (p, q) -> Arrays.compare(p, q));
		int[] ret = new int[a.length];
		for (int i = 0; i < x.length; i++) {
			ret[i] = x[i][1];
		}
		return ret;
	}

	public static int[] argRSort(int[] a) {
		int[]ret=argSort(a);
		reverse(ret);
		return ret;
	}
	
	public static int[] argRSort(long[] a) {
		int[]ret=argSort(a);
		reverse(ret);
		return ret;
	}

	/**
	 * unsigned int として昇順にソートする。
	 * O(N)
	 * @param a
	 */
	public static void sortUnsigned(int[] a) {
		int n = a.length;
		if (n <= 1) return;
		int[] b = new int[n];
		final int B = 256;
		final int mask = B - 1;
		int[] cnt = new int[B];
		int[] src = a;
		int[] dst = b;
		for (int shift = 0; shift < 32; shift += 8) {
			Arrays.fill(cnt, 0);
			for (int i = 0; i < n; i++) {
				int bucket = (src[i] >>> shift) & mask;
				cnt[bucket]++;
			}
			for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
			for (int i = n - 1; i >= 0; i--) {
				int bucket = (src[i] >>> shift) & mask;
				dst[--cnt[bucket]] = src[i];
			}
			int[] tmp = src;
			src = dst;
			dst = tmp;
		}
	}

	/**
	 * unsigned long として昇順にソートする。
	 * O(N)
	 * @param a
	 */
	public static void sortUnsigned(long[] a) {
		int n = a.length;
		if (n <= 1) return;
		long[] b = new long[n];
		final int B = 256;
		final int mask = B - 1;
		int[] cnt = new int[B];
		long[] src = a;
		long[] dst = b;
		for (int shift = 0; shift < 64; shift += 8) {
			Arrays.fill(cnt, 0);
			for (int i = 0; i < n; i++) {
				int bucket = (int) ((src[i] >>> shift) & mask);
				cnt[bucket]++;
			}
			for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
			for (int i = n - 1; i >= 0; i--) {
				int bucket = (int) ((src[i] >>> shift) & mask);
				dst[--cnt[bucket]] = src[i];
			}
			long[] tmp = src;
			src = dst;
			dst = tmp;
		}
	}

	/**
	 * unsigned int として降順にソートする。
	 * O(N)
	 * @param a
	 */
	public static void rsortUnsigned(int[] a) {
		sortUnsigned(a);
		reverse(a);
	}

	/**
	 * unsigned long として降順にソートする。
	 * O(N)
	 * @param a
	 */
	public static void rsortUnsigned(long[] a) {
		sortUnsigned(a);
		reverse(a);
	}

	/**
	 * unsigned int として a[idx[i]] が昇順になるようなインデックスの配列を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static int[] argSortUnsigned(int[] a) {
		int n = a.length;
		int[] idx = new int[n];
		for (int i = 0; i < n; i++) idx[i] = i;
		if (n <= 1) return idx;
		int[] tmpIdx = new int[n];
		final int B = 256;
		final int mask = B - 1;
		int[] cnt = new int[B];
		int[] srcIdx = idx;
		int[] dstIdx = tmpIdx;
		for (int shift = 0; shift < 32; shift += 8) {
			Arrays.fill(cnt, 0);
			for (int i = 0; i < n; i++) {
				int bucket = (a[srcIdx[i]] >>> shift) & mask;
				cnt[bucket]++;
			}
			for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
			for (int i = n - 1; i >= 0; i--) {
				int bucket = (a[srcIdx[i]] >>> shift) & mask;
				dstIdx[--cnt[bucket]] = srcIdx[i];
			}
			int[] tmp = srcIdx;
			srcIdx = dstIdx;
			dstIdx = tmp;
		}
		return srcIdx;
	}

	/**
	 * unsigned long として a[idx[i]] が昇順になるようなインデックスの配列を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static int[] argSortUnsigned(long[] a) {
		int n = a.length;
		int[] idx = new int[n];
		for (int i = 0; i < n; i++) idx[i] = i;
		if (n <= 1) return idx;
		int[] tmpIdx = new int[n];
		final int B = 256;
		final int mask = B - 1;
		int[] cnt = new int[B];
		int[] srcIdx = idx;
		int[] dstIdx = tmpIdx;
		for (int shift = 0; shift < 64; shift += 8) {
			Arrays.fill(cnt, 0);
			for (int i = 0; i < n; i++) {
				int bucket = (int) ((a[srcIdx[i]] >>> shift) & mask);
				cnt[bucket]++;
			}
			for (int i = 1; i < B; i++) cnt[i] += cnt[i - 1];
			for (int i = n - 1; i >= 0; i--) {
				int bucket = (int) ((a[srcIdx[i]] >>> shift) & mask);
				dstIdx[--cnt[bucket]] = srcIdx[i];
			}
			int[] tmp = srcIdx;
			srcIdx = dstIdx;
			dstIdx = tmp;
		}
		return srcIdx;
	}

	/**
	 * unsigned int として a[idx[i]] が降順になるようなインデックスの配列を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static int[] argRSortUnsigned(int[] a) {
		int[] ret = argSortUnsigned(a);
		reverse(ret);
		return ret;
	}

	/**
	 * unsigned long として a[idx[i]] が降順になるようなインデックスの配列を返す。
	 * O(N)
	 * @param a
	 * @return
	 */
	public static int[] argRSortUnsigned(long[] a) {
		int[] ret = argSortUnsigned(a);
		reverse(ret);
		return ret;
	}

	/**
	 * https://hos.ac/blog/#blog0002
	 * @param S
	 * @return
	 * verified:
	 */
	public static int[] argSort(char[][] S) {
		return ArrayUtils2D.argSort(S);
	}

	
	
	/**
	 * b[i]=(a[i]が安定ソート後に何番目か)となるbを返す
	 * b=inverse(argsort(a))である
	 * @param a
	 * @return
	 */
	public static int[] rank(long[] a) {
		return Permutation.inverse(argSort(a));
	}
	
	/**
	 * b[i]=(a[i]が安定ソート後に何番目か)となるbを返す
	 * b=inverse(argsort(a))である
	 * @param a
	 * @return
	 */
	public static int[] rank(int[] a) {
		return Permutation.inverse(argSort(a));
	}
	
	/**
	 * b[i]=(a[i]がソート後に何番目か)となるbを返す
	 * b=inverse(argsort(a))である
	 * @param a
	 * @return
	 */
	public static int[] rank(char[] a) {
		return Permutation.inverse(argSort(a));
	}
	
	
	

	
	public static <T> int[] argSort(T[] a, Comparator<T> comp) {
		Integer[] order=new Integer[a.length];
		for (int i = 0; i < a.length; i++) {
			order[i]=i;
		}
		Arrays.sort(order, (x, y)->comp.compare(a[x], a[y]));
		int[]ret=new int[a.length];
		for (int i = 0; i < a.length; i++) {
			ret[i]=order[i].intValue();
		}
		return ret;
	}

	
	
	public static int[] argSort(char[] a) {
		Integer[] order=new Integer[a.length];
		for (int i = 0; i < a.length; i++) {
			order[i]=i;
		}
		Arrays.sort(order, (x, y)->Character.compare(a[x], a[y]));
		int[]ret=new int[a.length];
		for (int i = 0; i < a.length; i++) {
			ret[i]=order[i].intValue();
		}
		return ret;
	}

	public static <T extends Comparable<? super T>> int[] argSort(T[] a) {
		Integer[] order=new Integer[a.length];
		for (int i = 0; i < a.length; i++) {
			order[i]=i;
		}
		Arrays.sort(order, (x, y)->a[x].compareTo(a[y]));
		int[]ret=new int[a.length];
		for (int i = 0; i < a.length; i++) {
			ret[i]=order[i].intValue();
		}
		return ret;
	}
	
	
	/**
	 * 下に凸なランダムな配列
	 * 
	 * @param n
	 * @return
	 */
	long[] randomConcaveLongArray(int n) {
		long[] a = ArrayUtils.randomLongArray(-10, 10, n);
		Arrays.sort(a);
		a = ArrayUtils.prefixSum(a);
		Random rnd = new Random();
		long base = rnd.nextLong(100);
		for (int i = 0; i < n; i++) {
			a[i] += base;
		}
		return a;
	}

	
	/**
	 * a配列の要素の総和を返す
	 * @param a
	 * @return
	 */
	public static long sum(long[][] a) {
		return ArrayUtils2D.sum(a);
	}
	
	public static long[] infs(int size) {
		long[]ret=new long[size];
		Arrays.fill(ret, Long.MAX_VALUE);
		return ret;
	}
	
	public static long[] ninfs(int size) {
		long[]ret=new long[size];
		Arrays.fill(ret, Long.MIN_VALUE);
		return ret;
	}
	
	public static long[] full(long val, int size) {
		long[]ret=new long[size];
		ArrayUtils.fill(ret, val);
		return ret;
	}
	
	public static int[] full(int val, int size) {
		int[]ret=new int[size];
		ArrayUtils.fill(ret, val);
		return ret;
	}
	

    /**[a,b)[c,d)を入れ替える。
     * 0,1,..,a-1, 
     * @param arr
     * @param a
     * @param b
     * @param c
     * @param d
     */
    public static void swapRange(int[] arr, int a, int b, int c, int d) {
    	if (!(a<b&&b<=c&&c<d))throw new AssertionError();
        int len = d - a;
        int[] tmp = new int[len];

        for (int i = 0; i < len; i++) {
            tmp[i] = arr[a + i];
        }
        
        for (int i = 0; i < d - c; i++) {
            arr[a+i] = tmp[c-a+i];
        }
        for (int i = 0; i < c-b; i++) {
			arr[a+d-c+i] = tmp[b-a+i];
		}
        
        for (int i = 0; i < b - a; i++) {
            arr[a+d-b+i] = tmp[i];
        }
    }
    
    
    public static void swapRange(boolean[] arr, int a, int b, int c, int d) {
        if (!(a < b && b <= c && c < d)) throw new AssertionError();
        int len = d - a;
        boolean[] tmp = new boolean[len];

        for (int i = 0; i < len; i++) {
            tmp[i] = arr[a + i];
        }
        
        for (int i = 0; i < d - c; i++) {
            arr[a+i] = tmp[c-a+i];
        }
        for (int i = 0; i < c-b; i++) {
			arr[a+d-c+i] = tmp[b-a+i];
		}
        for (int i = 0; i < b - a; i++) {
            arr[a+d-b+i] = tmp[i];
        }

    
    }

    /**
     * swapRange(arr, a, b, c, d)の逆関数
     * @param arr
     * @param a
     * @param b
     * @param c
     * @param d
     */
    public static void swapRangeInverse(int[] arr, int a, int b, int c, int d) {
        if (!(((a < b) && (b <= c)) && (c < d))) {
            throw new AssertionError();
        }
        int len = d - a;
        int[] tmp = new int[len];
        for (int i = 0; i < len; i++) tmp[i] = arr[a + i];
        
        for (int i = 0; i < b - a; ++i) {
        	arr[a + i] = tmp[(a+d-b) - a + i];
        }
        for (int i = 0; i < c-b; i++) {
			arr[b + i] = tmp[d-c+i];
		}
        for (int i = 0; i < d - c; ++i) {
        	arr[c + i] = tmp[i];
        }
    }

    public static void swapRangeInverse(boolean[] arr, int a, int b, int c, int d) {
        if (!(((a < b) && (b <= c)) && (c < d))) {
            throw new AssertionError();
        }
        int len = d - a;
        boolean[] tmp = new boolean[len];
        for (int i = 0; i < len; i++) tmp[i] = arr[a + i];

        for (int i = 0; i < b - a; ++i) {
        	arr[a + i] = tmp[(a+d-b) - a + i];
        }
        for (int i = 0; i < c-b; i++) {
			arr[b + i] = tmp[d-c+i];
		}
        for (int i = 0; i < d - c; ++i) {
        	arr[c + i] = tmp[i];
        }
    }

	



    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static char[] take(char[] s, int[] indices) {
    	char[]b=new char[indices.length];
    	for (int i = 0; i < indices.length; i++) {
			b[i]=s[indices[i]];
		}
    	return b;
    }
    
    
    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static int[][] take(int[][] s, int[] indices) {
		return ArrayUtils2D.take(s, indices);
	}
    
    
    public static char[][] take(char[][] s, int[] indices) {
		return ArrayUtils2D.take(s, indices);
	}
    
    
    public static char[][] take(char[][] s, ArrayList<Integer> indices) {
		return ArrayUtils2D.take(s, indices);
	}
    
    /**
     * b[i][j]=a[indices1[i]][indces2[j]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static int[][] take(int[][] s, int[] indices1, int[] indices2) {
		return ArrayUtils2D.take(s, indices1, indices2);
	}
    

    /**
     * b[i][j]=a[indices1[i]][indces2[j]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static boolean[][] take(boolean[][] s, int[] indices1, int[] indices2) {
		return ArrayUtils2D.take(s, indices1, indices2);
	}
    
    /**
     * b[i][j]=a[indices1[i]][indces2[j]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static long[][] take(long[][] s, int[] indices1, int[] indices2) {
		return ArrayUtils2D.take(s, indices1, indices2);
	}
    
    /**
     * b[i][j]=a[indices1[i]][indces2[j]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static long[][] take(long[][] s, ArrayList<Integer> indices1, ArrayList<Integer> indices2) {
		return ArrayUtils2D.take(s, indices1, indices2);
	}
    
    
    
    
    
    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static int[] take(int[] s, Integer[] indices) {
    	int[]b=new int[indices.length];
    	for (int i = 0; i < indices.length; i++) {
			b[i]=s[indices[i]];
		}
    	return b;
    }
    
    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static<T> T[] take(T[] s, Integer[] indices) {
        T[] b = Arrays.copyOf(s, indices.length);
        for (int i = 0; i < indices.length; i++) {
            b[i] = s[indices[i]];
        }
        return b;
    }
    

    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static int[] take(int[] s, int[] indices) {
    	int[]b=new int[indices.length];
    	for (int i = 0; i < indices.length; i++) {
			b[i]=s[indices[i]];
		}
    	return b;
    }

    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param s
     * @param indices
     * @return
     */
    public static int[] take(int[] s, ArrayList<Integer> indices) {
    	int[]b=new int[indices.size()];
    	for (int i = 0; i < indices.size(); i++) {
			b[i]=s[indices.get(i)];
		}
    	return b;
    }
    
    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param a
     * @param indices
     * @return
     */
    public static long[] take(long[] a, int[] indices) {
    	long[]b=new long[indices.length];
    	for (int i = 0; i < indices.length; i++) {
			b[i]=a[indices[i]];
		}
    	return b;
    }
    
    
    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param a
     * @param indices
     * @return
     */
    public static long[] take(long[] a, ArrayList<Integer> indices) {
    	long[]b=new long[indices.size()];
    	for (int i = 0; i < indices.size(); i++) {
			b[i]=a[indices.get(i)];
		}
    	return b;
    }
    
    /**
     * b[i]=a[indices[i]]となるbを返す。
     * @param a
     * @param indices
     * @return
     */
    public static long[] take(long[] a, Integer[] indices) {
    	long[]b=new long[indices.length];
    	for (int i = 0; i < indices.length; i++) {
			b[i]=a[indices[i]];
		}
    	return b;
    }

    
    /**
     * aの部分文字列でpatternと一致するものを数える。
     * @param a
     * @param pattern
     * @return
     */
    public static long countSubsequenceMatches(int[] a, int[] pattern) {
    	long[]dp=new long[pattern.length+1];
    	dp[0]=1;
    	for (int i = 0; i < a.length; i++) {
    		long[]ndp=Arrays.copyOf(dp, dp.length);
    		for (int j = 0; j < pattern.length; j++) {//何文字マッチしたか
				if(a[i]==pattern[j]) {
					ndp[j+1]+=dp[j];
				}
			}
    		dp=ndp;	
    	}
    	return dp[pattern.length];
    }

    /**
     * a[i]=vとなる最初のindexを返す。存在しないときは-1を返す。
     * @param v
     * @param a
     * @return
     */
    public static int indexOf(int[] a, int v) {
    	int i=0;
    	while(i<a.length && a[i] != v) {
    		++i;
    	}
    	if (i==a.length)return -1;
    	return i;
    }
    
    /**
     * a[i]=vとなる最初のindexを返す。存在しないときは-1を返す。
     * @param v
     * @param a
     * @return
     */
    public static int indexOf(char[] a, char v) {
    	int i=0;
    	while(i<a.length && a[i] != v) {
    		++i;
    	}
    	if (i==a.length)return -1;
    	return i;
    }
    
    /**
     * f.test(a[i])=trueとなる最初のindexを返す。存在しないときは-1を返す。
     * @param v
     * @param a
     * @return
     */
    public static int indexOf(char[] a, CharPredicate f) {
        for (int i = 0; i < a.length; i++) {
            if (f.test(a[i])) return i;
        }
        return -1;
    }
    
    
    
    /**
     * a[i]=vとなる最初のindexを返す。存在しないときは-1を返す。
     * @param v
     * @param a
     * @return
     */
    public static int indexOf(long[] a, long v) {
    	int i=0;
    	while(i<a.length && a[i] != v) {
    		++i;
    	}
    	if (i==a.length)return -1;
    	return i;
    }
    
    

    /**
     * a[i]=vとなる最後のindexを返す。存在しないときは-1を返す。
     * @param v
     * @param a
     * @return
     */
    public static int lastIndexOf(int[] a, int v) {
    	int i=a.length-1;
    	while(i>=0&&a[i]!=v) {
    		--i;
    	}
    	return i;
    }
    
    /**
     * a[i]=vとなる最後のindexを返す。存在しないときは-1を返す。
     * @param v
     * @param a
     * @return
     */
    public static int lastIndexOf(char[] a, char v) {
    	int i=a.length-1;
    	while(i>=0&&a[i]!=v) {
    		--i;
    	}
    	return i;
    }
    
    public static String to01(boolean[] a) {
    	char[] cs=new char[a.length];
    	for (int i = 0; i < a.length; i++) {
			if(a[i])cs[i]='0';
			else cs[i]='1';
		}
    	return String.valueOf(cs);
    }
    
    public static int[] compress(int[] a) {
    	int[][]b=new int[a.length][2];
    	for (int i = 0; i < a.length; i++) {
    		b[i][0]=a[i];
    		b[i][1]=i;
		}
    	sort(b);
    	int[]ret=new int[a.length];
    	int v=0;
    	for (int i = 0; i < b.length; i++) {
			int j=i;
			while(j+1<b.length && b[i][0]==b[j+1][0])++j;
			for (int k = i; k <= j; k++) {
				ret[b[k][1]] = v;
			}
			v++;
			i=j;
    	}
    	return ret;
    }
    
    public static int[] compress(long[] a) {
    	long[][]b=new long[a.length][2];
    	for (int i = 0; i < a.length; i++) {
    		b[i][0]=a[i];
    		b[i][1]=i;
		}
    	sort(b);
    	int[]ret=new int[a.length];
    	int v=0;
    	for (int i = 0; i < b.length; i++) {
			int j=i;
			while(j+1<b.length && b[i][0]==b[j+1][0])++j;
			for (int k = i; k <= j; k++) {
				ret[(int)b[k][1]] = v;
			}
			v++;
			i=j;
    	}
    	return ret;
    }

    
    public static <T> boolean isSortable(T[] arr, Comparator<T> comp) {
    	Integer[] order=new Integer[arr.length];
    	for (int i = 0; i < order.length; i++) {
			order[i]=i;
		}
    	try {
    		Arrays.sort(order, (i, j)->comp.compare(arr[i], arr[j]));
    		return true;
    	}catch (IllegalArgumentException e) {
    		return false;
    	}
    }
    
    
    public static <T> boolean trySort(T[] arr, Comparator<T> comp) {
    	try {
    		Arrays.sort(arr, comp);
    		return true;
    	}catch (IllegalArgumentException e) {
    		return false;
    	}
    }
    /**
     * https://atcoder.jp/contests/abc283/submissions/72123920
     * @param a
     * @return
     */
    public static long[] xorbase(long[] a) {
		long[]ret=new long[64];
		int size=0;
		Queue<Long>que=new ArrayDeque<>();
		for (int i = 0; i < a.length; i++) {
			if(a[i]==0)continue;
			que.add(a[i]);
		}
		while(!que.isEmpty()) {
			long v=que.poll();
			ret[size++]=v;
			for (int i = que.size()-1; i >= 0; i--) {
				long u=que.poll();
				u=Math.min(u, u^v);
				if(u!=0)que.add(u);
			}
		}
		ret=Arrays.copyOf(ret, size);
		for (int i = 0; i < ret.length; i++) {
			Arrays.sort(ret);
			for (int j = 0; j < ret.length; j++) {
				if(j==ret.length-1-i)continue;
				ret[j]=Math.min(ret[j], ret[j]^ret[ret.length-1-i]);
			}
		}
		return Arrays.copyOf(ret, size);
	}
    
    
    public static void pointwiseMax(long[] values, long[] lowerBounds) {
		if(values.length < lowerBounds.length) throw new AssertionError();
		for (int i = 0; i < lowerBounds.length; i++) {
			values[i]=Math.max(values[i], lowerBounds[i]);
		}
	}
    
    public static void pointwiseMin(long[] values, long[] upperBounds) {
		if(values.length < upperBounds.length) throw new AssertionError();
		for (int i = 0; i < upperBounds.length; i++) {
			values[i]=Math.min(values[i], upperBounds[i]);
		}
	}
    
    public static void shuffle(int[] a) {
    	Random rnd=new Random();
    	for (int i = 0; i < a.length; i++) {
			int j=rnd.nextInt(i, a.length);
			if(i!=j) {
				var tmp = a[i];
				a[i] = a[j];
				a[j] = tmp;
			}
    	}
    }
    
    public static long[] map(long[] a, LongUnaryOperator f) {
    	long[] ret = new long[a.length];
    	for (int i = 0; i < a.length; i++) {
			ret[i] = f.applyAsLong(a[i]);
		}
    	return ret;
    }
    
    
    public static int[] map(int[] a, IntUnaryOperator f) {
    	int[] ret = new int[a.length];
    	for (int i = 0; i < a.length; i++) {
			ret[i] = f.applyAsInt(a[i]);
		}
    	return ret;
    }
    
    
    static void tr(Object...objects) {System.out.println(Arrays.deepToString(objects));}

}
