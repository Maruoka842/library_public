package library.util.poset;

import java.util.Arrays;

import library.util.MathUtils;
import library.util.polynomial.PolynomialFpDynamic;

/**
 * 二項係数変換による部分集合の最小値・最大値和。
 */
public final class SubsetExtremumTransform {
	private SubsetExtremumTransform() {}

	private static void checkModLength(int n, long mod) {
		if (mod <= n) throw new IllegalArgumentException("array length must be at most mod");
	}

	private static long[] convolution(long[] a, long[] b, long mod) {
		return PolynomialFpDynamic.of(mod).mul(a, b);
	}

	private static long[] factorials(int n, long mod) {
		long[] f = new long[n + 1];
		f[0] = 1;
		for (int i = 1; i <= n; i++) f[i] = f[i - 1] * i % mod;
		return f;
	}

	private static long normalize(long x, long mod) {
		x %= mod;
		return x < 0 ? x + mod : x;
	}

	private static long[] inverseFactorials(int n, long mod, long[] factorial) {
		long[] f = new long[n + 1];
		f[n] = MathUtils.modInv(factorial[n], mod);
		for (int i = n; i > 0; i--) f[i - 1] = f[i] * i % mod;
		return f;
	}

	private static long[] extremumTransformMod(long[] x, long mod, boolean min) {
		int n = x.length;
		checkModLength(n, mod);
		long[] fac = factorials(n, mod), ifac = inverseFactorials(n, mod, factorials(n, mod));
		long[] p = new long[n], q = new long[n];
		for (int i = 0; i < n; i++) {
			int index = min ? i : n - 1 - i;
			p[index] = normalize(x[i], mod) * fac[min ? n - 1 - i : i] % mod;
			q[i] = ifac[i];
		}
		long[] c = convolution(p, q, mod);
		long[] out = new long[n + 1];
		for (int r = 1; r <= n; r++) {
			long v = c[n - r] * ifac[r - 1] % mod;
			out[r] = v;
		}
		return out;
	}

	private static long[] inverseMaxTransformMod(long[] b, long mod) {
		int n = b.length - 1;
		checkModLength(n, mod);
		long[] fac = factorials(n, mod), ifac = inverseFactorials(n, mod, factorials(n, mod));
		long[] p = new long[n], q = new long[n];
		for (int i = 0; i < n; i++) {
			p[n - 1 - i] = normalize(b[i + 1], mod) * fac[i] % mod;
			q[i] = (i & 1) == 0 ? ifac[i] : (mod - ifac[i]) % mod;
		}
		long[] c = convolution(p, q, mod);
		long[] x = new long[n];
		for (int k = 1; k <= n; k++) x[k - 1] = c[n - k] * ifac[k - 1] % mod;
		return x;
	}

	/**
	 * 昇順列 x_1,...,x_n に対し a_r = Σ_{i=1}^{n-r+1} C(n-i,r-1)x_i を返す。
	 * 添字は1始まりの式に対応し、返却配列の添字0は未使用である。
	 * 計算量: O(n^2)
	 * @param x 昇順列
	 * @return a_1,...,a_n
	 */
	// 未テスト
	public static long[] subsetMinTransform(long[] x) {
		int n = x.length;
		long[] a = new long[n + 1];
		for (int i = 0; i < n; i++) {
			long c = 1;
			for (int r = 1; r <= n - i; r++) {
				a[r] += c * x[i];
				if (r < n - i) c = c * (n - i - r) / r;
			}
		}
		return a;
	}

	/**
	 * 昇順列 x_1,...,x_n に対し a_r = Σ_{i=1}^{n-r+1} C(n-i,r-1)x_i (mod p) を返す。
	 * p は素数、n < p とする。計算量: O(n log n)
	 * @param x 昇順列
	 * @param p 法
	 * @return a_1,...,a_n を添字1始まりで格納した配列
	 * @throws IllegalArgumentException n >= p の場合
	 */
	// 未テスト
	public static long[] subsetMinTransform(long[] x, long p) {
		return extremumTransformMod(x, p, true);
	}

	/**
	 * 昇順列 x_1,...,x_n に対し b_r = Σ_{i=r}^n C(i-1,r-1)x_i を返す。
	 * 添字は1始まりの式に対応し、返却配列の添字0は未使用である。
	 * 計算量: O(n^2)
	 * @param x 昇順列
	 * @return b_1,...,b_n
	 */
	// 未テスト
	public static long[] subsetMaxTransform(long[] x) {
		int n = x.length;
		long[] b = new long[n + 1];
		for (int i = 1; i <= n; i++) {
			long c = 1;
			for (int r = 1; r <= i; r++) {
				b[r] += c * x[i - 1];
				if (r < i) c = c * (i - r) / r;
			}
		}
		return b;
	}

	/**
	 * 昇順列 x_1,...,x_n に対し b_r = Σ_{i=r}^n C(i-1,r-1)x_i (mod p) を返す。
	 * p は素数、n < p とする。計算量: O(n log n)
	 * @param x 昇順列
	 * @param p 法
	 * @return b_1,...,b_n を添字1始まりで格納した配列
	 * @throws IllegalArgumentException n >= p の場合
	 */
	// 未テスト
	public static long[] subsetMaxTransform(long[] x, long p) {
		return extremumTransformMod(x, p, false);
	}

	/**
	 * min変換 a_1,...,a_n から a_{n-k+1} = Σ_{i=1}^k C(n-i,k-1)x_i を満たす x_k を順に復元する。
	 * 入力の添字0は無視され、返却配列は x_1,...,x_n を添字0始まりで格納する。
	 * 計算量: O(n^2)
	 * @param a min変換値。長さは n+1
	 * @return 復元列 x
	 */
	// 未テスト
	public static long[] inverseSubsetMinTransform(long[] a) {
		int n = a.length - 1;
		long[] x = new long[n];
		for (int k = 1; k <= n; k++) {
			int subsetSize = n - k + 1;
			long value = a[subsetSize];
			for (int i = 1; i < k; i++) value -= binomial(n - i, subsetSize - 1) * x[i - 1];
			x[k - 1] = value / binomial(n - k, subsetSize - 1);
		}
		return x;
	}

	/**
	 * min変換 a_1,...,a_n の逆変換を F_p 上で返す。p は素数、n < p とする。
	 * 計算量: O(n log n)
	 * @param a min変換値。長さは n+1
	 * @param p 法
	 * @return 復元列 x
	 * @throws IllegalArgumentException n >= p の場合
	 */
	// 未テスト
	public static long[] inverseSubsetMinTransform(long[] a, long p) {
		long[] y = inverseMaxTransformMod(a, p);
		for (int i = 0, j = y.length - 1; i < j; i++, j--) {
			long t = y[i]; y[i] = y[j]; y[j] = t;
		}
		return y;
	}

	private static long binomial(int n, int k) {
		if (k < 0 || k > n) return 0;
		long result = 1;
		for (int i = 1; i <= k; i++) result = result * (n - i + 1) / i;
		return result;
	}

	/**
	 * max変換 b_1,...,b_n から b_k = Σ_{i=k}^n C(i-1,k-1)x_i を満たす x_i を後ろから復元する。
	 * 入力の添字0は無視され、返却配列は x_1,...,x_n を添字0始まりで格納する。
	 * 計算量: O(n^2)
	 * @param b max変換値。長さは n+1
	 * @return 復元列 x
	 */
	// 未テスト
	public static long[] inverseSubsetMaxTransform(long[] b) {
		int n = b.length - 1;
		long[] x = new long[n];
		for (int k = n; k >= 1; k--) {
			long value = b[k];
			for (int i = k + 1; i <= n; i++) value -= binomial(i - 1, k - 1) * x[i - 1];
			x[k - 1] = value;
		}
		return x;
	}

	/**
	 * max変換 b_1,...,b_n の逆変換を F_p 上で返す。p は素数、n < p とする。
	 * 計算量: O(n log n)
	 * @param b max変換値。長さは n+1
	 * @param p 法
	 * @return 復元列 x
	 * @throws IllegalArgumentException n >= p の場合
	 */
	// 未テスト
	public static long[] inverseSubsetMaxTransform(long[] b, long p) {
		return inverseMaxTransformMod(b, p);
	}
}
