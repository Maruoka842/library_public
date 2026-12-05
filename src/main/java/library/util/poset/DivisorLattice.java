package library.util.poset;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.LongBinaryOperator;

import library.util.ArrayUtils;
import library.util.Fp;
import library.util.Itertools;
import library.util.MathUtils;
import library.util.Sieve;
import library.util.collections.ArrayOnQuotient;
import library.util.collections.LongArrayList;
import library.util.seq.SortedArrays;

public class DivisorLattice {
	
    
	/**
	 * 約数束 (divisor lattice) 上の関数を，
	 * その部分順序集合に制限した上での Möbius 変換を計算する。
	 *
	 * <p>{@code divs} を割り切り関係で順序付けられた集合とみなし，
	 * {@code a[i]} を {@code divs.get(i)} における関数値とする。
	 * このメソッドは，各 {@code x = divs.get(i)} に対して
	 *
	 * <pre>{@code
	 * a[i] = Σ f(d)  （d | x, d ∈ divs）
	 * }</pre>
	 *
	 * のように約数ゼータ変換された値 {@code a} から，元の関数 {@code f} を復元する。
	 *
	 * <p>すなわち，約数束におけるゼータ変換
	 *
	 * <pre>{@code
	 * g(x) = Σ f(d)  （d | x）
	 * }</pre>
	 *
	 * の逆変換を，整数全体ではなく {@code divs} が張る部分順序集合上で行う。
	 *
	 * <p>実装は，各素数 {@code p} による被覆関係
	 * {@code d → d * p} に沿って，ゼータ変換で加算された寄与を逆向きに打ち消すことで
	 * 元の値を復元している。
	 * ゼータ変換では小さい約数側から大きい倍数側へ値を伝播させるのに対し，
	 * このメソッドでは逆変換のために，添字を大きい側から小さい側へ逆順に走査する。
	 *
	 * <h2>前提条件</h2>
	 * <ul>
	 *   <li>{@code divs} は昇順にソートされていること</li>
	 *   <li>{@code a.length == divs.size()} であること</li>
	 *   <li>divs 上に張った x -> x*p 辺によるゼータ変換の逆変換</li>
	 * </ul>
	 *
	 * <h2>計算量</h2>
	 *  O(|divs| × |primes|)。
	 *
	 * <h2>備考</h2>
	 * このメソッドは {@link #zetaOnSubposet(long[], ArrayList, ArrayList, long)} の逆変換になっており，
	 * 適切な入力に対して
	 *
	 * <pre>{@code
	 * moebius(zeta(f, divs, primes, mod), divs, primes, mod)
	 * }</pre>
	 *
	 * は {@code f} を復元する。
	 *
	 * @param a      約数ゼータ変換後の関数値配列
	 * @param divs   約数集合（割り切り順序で扱う部分集合）
	 * @param primes 被覆関係を生成するための素数集合
	 * @param mod    加算・減算に用いる法
	 * @return Möbius 変換後の配列（元の関数値）
	 */
	public static long[] moebiusOnSubposet(long[] a, LongArrayList divs, LongArrayList primes, long mod) {
		//https://atcoder.jp/contests/abc349/submissions/80913891
	    int n = divs.size();
	    long max = divs.get(n - 1);
	    long[] b = Arrays.copyOf(a, a.length);
		for (long p : primes) {
		    int j = n - 1;
		    for (int i = n - 1; i >= 0; i--) {
		        long d = divs.get(i);
		        if (d > max / p) continue;// 降順なので、先頭の方は読み飛ばす
		        long nd = d * p;
		        while (divs.get(j) > nd) j--;
		        if (divs.get(j) == nd) b[j] = (b[j] + mod - b[i]) % mod;
		    }
		}
		return b;
	}
	
    /**
     * 約数束 (divisor lattice) 上の関数を，
     * その部分順序集合（特に下に閉じた部分集合）に制限した上でのゼータ変換を計算する。
     *
     * <p>{@code divs} を割り切り関係で順序付けられた集合とみなし，
     * {@code a[i]} を {@code divs.get(i)} における関数値とする。
     * このとき，各 {@code x = divs.get(i)} に対して
     *
     * <pre>{@code
     * b[i] = Σ a[j]  （divs.get(j) が x を割り切る）
     * }</pre>
     *
     * を満たす配列 {@code b} を返す。
     *
     * <p>すなわち，約数束におけるゼータ変換
     *
     * <pre>{@code
     * g(x) = Σ f(d)  （d | x）
     * }</pre>
     *
     * を，整数全体ではなく {@code divs} が張る部分順序集合上で計算する。
     *
     * <p>実装は，各素数 {@code p} による被覆関係
     * {@code d → d * p} を用いて値を上方へ伝播させることで，
     * 約数関係に沿った累積和を構成している。
     *
     * <h2>前提条件</h2>
     * <ul>
     *   <li>{@code divs} は昇順にソートされていること</li>
     *   <li>{@code a.length == divs.size()} であること</li>
     * </ul>
     *
     * <h2>計算量</h2>
     * O(|divs| × |primes|)。
     * @param a      関数値配列（{@code a[i]} は {@code divs.get(i)} に対応）
     * @param divs   約数集合（割り切り順序で扱う部分集合）
     * @param primes 被覆関係を生成するための素数集合
     * @param mod    加算に用いる法
     * @return 約数ゼータ変換後の配列
     */
	public static long[] zetaOnSubposet(long[] a, LongArrayList divs, LongArrayList primes, long mod) {
		//https://atcoder.jp/contests/abc349/submissions/80913891
		int n = divs.size();
	    long max = divs.get(n - 1);
	    long[] b = Arrays.copyOf(a, a.length);
	    for (long p : primes) {
	        int j = 0;
	        for (int i = 0; i < n; i++) {
	            long d = divs.get(i);
	            if (d > max / p) break;      // これ以降は全部超えるので continue ではなく break
	            long nd = d * p;
	            while (divs.get(j) < nd) j++; // nd <= max なので j は n-1 を超えない
	            if (divs.get(j) == nd) b[j] = (b[j] + b[i]) % mod;
	        }
	    }
	    return b;
	}

    /**
     * 約数束上の zeta 変換を、任意の二項演算で行う。
     * 更新は {@code b[id] = op.applyAsLong(b[id], b[i])} の順で適用される。
     * @param a 各約数に対応する値の配列
     * @param divs 昇順に並んだ約数列
     * @param primes 最大元の相異なる素因数列
     * @param op 伝播先の値と伝播元の値をマージする演算
     * @return zeta 変換後の配列
     */
    public static long[] zeta(long[] a, ArrayList<Long> divs, ArrayList<Long> primes, LongBinaryOperator op) {
    	//https://atcoder.jp/contests/abc349/submissions/71431698
    	long[]b=Arrays.copyOf(a, a.length);
    	for (long p:primes) {
    		for (int i = 0; i < divs.size(); i++) {
    			if(divs.get(i)<=divs.get(divs.size()-1)/p) {
    				long nd=divs.get(i)*p;
				int id=SortedArrays.floor(divs, nd);
    				if(divs.get(id)!=nd)continue;
    				b[id]=op.applyAsLong(b[id], b[i]);
    			}
			}
    	}
    	return b;
    }
    
    
    /**
     * 未検証！！！
     * @param a
     * @return
     */
    public static long[] moebius(long[] a) {
    	long[]b=Arrays.copyOf(a, a.length);
        for (int i = 1; i < a.length; ++i) {
            for (int j = 2*i; j < a.length; j+=i) {
                b[j] -= b[i];
            }
        }
    	return b;
    }
    
    /**
     * @param a
     * @return
     */
    public static long[] moebius(long[] a, long mod) {
    	long[]b=Arrays.copyOf(a, a.length);
        for (int i = 1; i < a.length; ++i) {
            for (int j = 2*i; j < a.length; j+=i) {
                b[j] -= b[i];
                b[j] = (b[j] + mod) % mod;
            }
        }
    	return b;
    }

    /**
     * 未テスト。
     * {@code g[x] = Σ_(d | x) f[d]} に対し、
     * {@code h[x] = Σ_(d | x, d != x) f[d] = g[x] - f[x]} を返す。
     * 入力配列は変更しない。
     *
     * <p>計算量: {@code O(N log N)}、追加領域: {@code O(N)}。
     *
     * @param g divisor zeta 変換済みの長さ {@code N} の配列
     * @return strict divisor zeta 変換後の配列
     */
    public static long[] strictZetaFromZeta(long[] g) {
        long[] f = moebius(g);
        for (int i = 0; i < g.length; ++i) f[i] = g[i] - f[i];
        return f;
    }

    /**
     * 未テスト。
     * {@code g[x] = Σ_(d | x) f[d] (mod mod)} に対し、
     * {@code h[x] = Σ_(d | x, d != x) f[d] = g[x] - f[x] (mod mod)} を返す。
     * 入力の各要素は {@code [0, mod)} にあるものとし、入力配列は変更しない。
     *
     * <p>計算量: {@code O(N log N)}、追加領域: {@code O(N)}。
     *
     * @param g divisor zeta 変換済みの長さ {@code N} の配列
     * @param mod 法
     * @return strict divisor zeta 変換後の配列
     */
    public static long[] strictZetaFromZeta(long[] g, long mod) {
        long[] f = moebius(g, mod);
        for (int i = 0; i < g.length; ++i) {
            f[i] = g[i] - f[i];
            if (f[i] < 0) f[i] += mod;
        }
        return f;
    }
    
    /**
     * @param a
     * @param mod
     * @return
     */
    public static long[] supsetMoebius(long[] a, long mod) {
    	//https://atcoder.jp/contests/abc248/submissions/72061542
    	long[]b=Arrays.copyOf(a, a.length);
    	Sieve.expandPrimes(a.length+1);
    	for (int i=2;i<a.length;++i) {
    		if(Sieve.isPrime(i)) {
    			for (int j = 1; i * j < a.length; j ++) {
					b[j] += mod - b[i * j];
					if (b[j] >= mod) b[j] -= mod;
    			}
    		}
    	}
    	return b;
    }
    
    
	/**
	 * a[a.length-1]は最大元として扱う。
	 * @param a
	 * @return
	 */
    public static long[] supsetMoebius(long[] a) {
    	//verified:https://atcoder.jp/contests/abc361/submissions/70345263
    	Sieve.expandPrimes(a.length);
    	long[] b=Arrays.copyOf(a, a.length - 1);
    	for (int i = 1; i < b.length; i++) {
			b[i] -= a[a.length - 1];
		}
    	for (int i = 2; i < b.length; i++) {
    		if(Sieve.isPrime(i)) {
				for (int j = 1; j <= (b.length-1)/i; j++) {
					b[j] -= b[i * j];
				}
			}
		}
    	return ArrayUtils.concat(b, new long[] {a[a.length - 1]});
    }

    /**
     * 未テスト。
     * {@link #supsetMoebius(long[])} が定める順序で
     * {@code g[x] = Σ_(x <= m) f[m]} に対し、
     * {@code h[x] = Σ_(x < m) f[m] = g[x] - f[x]} を返す。
     * 入力配列は変更しない。
     *
     * <p>計算量: {@code O(N log N)}、追加領域: {@code O(N)}。
     *
     * @param g multiple zeta 変換済みの長さ {@code N} の配列
     * @return strict multiple zeta 変換後の配列
     */
    public static long[] supsetStrictZetaFromZeta(long[] g) {
        long[] f = supsetMoebius(g);
        for (int i = 0; i < g.length; ++i) f[i] = g[i] - f[i];
        return f;
    }

    /**
     * 未テスト。
     * {@code g[x] = Σ_(x | m) f[m] (mod mod)} に対し、
     * {@code h[x] = Σ_(x | m, x != m) f[m] = g[x] - f[x] (mod mod)} を返す。
     * 入力の各要素は {@code [0, mod)} にあるものとし、入力配列は変更しない。
     *
     * <p>計算量: {@code O(N log N)}、追加領域: {@code O(N)}。
     *
     * @param g multiple zeta 変換済みの長さ {@code N} の配列
     * @param mod 法
     * @return strict multiple zeta 変換後の配列
     */
    public static long[] supsetStrictZetaFromZeta(long[] g, long mod) {
        long[] f = supsetMoebius(g, mod);
        for (int i = 0; i < g.length; ++i) {
            f[i] = g[i] - f[i];
            if (f[i] < 0) f[i] += mod;
        }
        return f;
    }
    

	/**
	 * @param a
	 * @return
	 */
    public static long[] supsetZeta(long[] a) {
    	//https://atcoder.jp/contests/abc393/submissions/75161322
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = 1; i < a.length; ++i) {
        	for (int j = 2*i; j < a.length; j+=i) {
				b[i]+=b[j];
			}
        }
    	return b;
    }

    public static long[] supsetZeta(long[] a, LongBinaryOperator op) {
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = 1; i < a.length; ++i) {
        	for (int j = 2*i; j < a.length; j+=i) {
        		b[i]=op.applyAsLong(b[i], b[j]);
			}
        }
    	return b;
    }

    public static long[] zeta(long[] a) {
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = a.length-1; i >=1; --i) {
        	for (int j = 2*i; j < a.length; j+=i) {
				b[j]+=b[i];
			}
        }
    	return b;
    }

    public static long[] zeta(long[] a, LongBinaryOperator op) {
    	//https://atcoder.jp/contests/abc393/submissions/75161322
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = a.length-1; i >=1; --i) {
        	for (int j = 2*i; j < a.length; j+=i) {
        		b[j]=op.applyAsLong(b[i], b[j]);
			}
        }
    	return b;
    }
    
    /**
     * 未テスト
     * c[k] = Σ[k = gcd(i, j)] a[i]b[j]
     * @param a
     * @param b
     * @return
     */
    public static long[] gcdConvolution(long[] a, long[] b) {
    	if (a[0] !=0 || b[0] != 0) throw new AssertionError();
    	if (a.length != b.length) throw new AssertionError();
    	int n = a.length;
    	long[] a2 = supsetZeta(a);
    	long[] b2 = supsetZeta(b);
    	for (int i = 1; i < n; i++) {
			a2[i] *= b2[i];
		}
    	Sieve.expandPrimes(n + 1);
    	for (int i = 2; i < n; ++i) {
    		if(Sieve.isPrime(i)) {
    			for (int j = 1; i * j < n; j ++) {
					a2[j] -= a2[i * j];
    			}
    		}
    	}
    	return a2;
    }
    
    
    /**
     * C[k] = Σ_{gcd(A[i], B[j]) = k} f[i] * g[j]   (k = 1..V)
     * A.length == f.length, B.length == g.length。
     * 計算量 O(V log V + N + M)
     */
    public static long[] gcdConvolution(int[] A, int[] B, long[] f, long[] g) {
        if (A.length != f.length || B.length != g.length) throw new AssertionError();
        int V = 0;
        for (int x : A) V = Math.max(V, x);
        for (int x : B) V = Math.max(V, x);

        long[] sf = new long[V + 1], sg = new long[V + 1];
        for (int i = 0; i < A.length; i++) sf[A[i]] += f[i];
        for (int j = 0; j < B.length; j++) sg[B[j]] += g[j];

        sf = supsetZeta(sf);   // sf[d] = Σ_{d | A[i]} f[i]
        sg = supsetZeta(sg);
        for (int d = 1; d <= V; d++) sf[d] *= sg[d];
        sf[0] = 0;

        Sieve.expandPrimes(V + 1);
        for (int p = 2; p <= V; p++) {
            if (Sieve.isPrime(p)) {
                for (int j = 1; (long) p * j <= V; j++) sf[j] -= sf[p * j];
            }
        }
        return sf;
    }

    /**
     * C[k] = Σ_{gcd(A[i], B[j]) = k} f[i] * g[j]   (k = 1..V)
     * A.length == f.length, B.length == g.length。
     * 計算量 O(V log V + N + M)
     */
    public static long[] gcdConvolution(int[] A, int[] B, long[] f, long[] g, long mod) {
        if (A.length != f.length || B.length != g.length) throw new AssertionError();
        int V = 0;
        for (int x : A) V = Math.max(V, x);
        for (int x : B) V = Math.max(V, x);

        long[] sf = new long[V + 1], sg = new long[V + 1];
        for (int i = 0; i < A.length; i++) {
            sf[A[i]] = (sf[A[i]] + (f[i] % mod + mod)) % mod;
        }
        for (int j = 0; j < B.length; j++) {
            sg[B[j]] = (sg[B[j]] + (g[j] % mod + mod)) % mod;
        }

        sf = supsetZeta(sf, (x, y) -> (x + y) % mod);
        sg = supsetZeta(sg, (x, y) -> (x + y) % mod);
        for (int d = 1; d <= V; d++) sf[d] = sf[d] * sg[d] % mod;
        sf[0] = 0;
        return supsetMoebius(sf, mod);
    }

    /**
     * D[j] = Σ_i f[i] * h[gcd(A[i], B[j])]   (j = 0..B.length-1)
     * h.length >= V + 1 (V = max(A, B))。
     * 計算量 O(V log V + N + M)
     */
    public static long[] gcdConvolutionTranspose(int[] A, int[] B, long[] f, long[] h) {
        if (A.length != f.length) throw new AssertionError();
        int V = 0;
        for (int x : A) V = Math.max(V, x);
        for (int x : B) V = Math.max(V, x);
        if (h.length < V + 1) throw new AssertionError();

        long[] sf = new long[V + 1];
        for (int i = 0; i < A.length; i++) sf[A[i]] += f[i];
        sf = supsetZeta(sf);                           // sf[d] = Σ_{d | A[i]} f[i]

        // h[x] = Σ_{d | x} coeff[d} となる coeff。gcd(a,b) の約数 = 共通約数なので
        // h[gcd(a,b)] = Σ_{d | a, d | b} coeff[d]
        long[] coeff = moebius(Arrays.copyOf(h, V + 1));
        for (int d = 1; d <= V; d++) coeff[d] *= sf[d];
        coeff[0] = 0;
        long[] w = zeta(coeff);                        // w[x] = Σ_{d | x} coeff[d] * sf[d]

        long[] D = new long[B.length];
        for (int j = 0; j < B.length; j++) D[j] = w[B[j]];
        return D;
    }
    
    /**
     * D[j] = Σ_i f[i] * h[gcd(A[i], B[j])]   (j = 0..B.length-1)
     * h.length >= V + 1 (V = max(A, B))。
     * 計算量 O(V log V + N + M)
     */
    public static long[] gcdConvolutionTranspose(int[] A, int[] B, long[] f, long[] h, long mod) {
        if (A.length != f.length) throw new AssertionError();
        int V = 0;
        for (int x : A) V = Math.max(V, x);
        for (int x : B) V = Math.max(V, x);
        if (h.length < V + 1) throw new AssertionError();

        long[] sf = new long[V + 1];
        for (int i = 0; i < A.length; i++) {
            sf[A[i]] = (sf[A[i]] + (f[i] % mod + mod)) % mod;
        }
        sf = supsetZeta(sf, (x, y) -> (x + y) % mod);

        long[] hh = new long[V + 1];
        for (int i = 0; i <= V; i++) hh[i] = (h[i] % mod + mod) % mod;
        long[] coeff = moebius(hh, mod);
        for (int d = 1; d <= V; d++) coeff[d] = coeff[d] * sf[d] % mod;
        coeff[0] = 0;
        long[] w = zeta(coeff, (x, y) -> (x + y) % mod);

        long[] D = new long[B.length];
        for (int j = 0; j < B.length; j++) D[j] = w[B[j]];
        return D;
    }
    
    /**
     * 約数 d ごとの集計を行うコールバック。
     * {@link #gcdDistribution} が d = max(A), ..., 1 の降順に 1 回ずつ呼び出す。
     */
    @FunctionalInterface
    public interface DivisorSum {
        /**
         * 全要素 i について A[i] が d の倍数となる T ∈ 𝒯 の w(T) の総和を返す。
         *
         * <p>A[i] が d の倍数となる添字 i 全体が、昇順に indices[l..r) に入っている。
         * indices は共有配列なので変更しないこと。l == r の場合は 0 を返すこと。
         */
        long apply(int d, int[] indices, int l, int r);
    }

    /**
     * C[k] = Σ_{T ∈ 𝒯, gcd(A[i] : i ∈ T) = k} w(T) を返す。
     *
     * <p>𝒯(空集合を含まない)と w は {@code sum} が定める。
     *
     * <p>返り値は長さ max(A) + 1 で C[0] = 0。A が空なら長さ 1 のゼロ配列。
     *
     * <p>呼び出し側は、全ての A[i] が 1 以上であること、および w の集計と
     * 反転の中間計算で long がオーバーフローしないことを保証すること。
     *
     * <p>V = max(A)、D = Σ_i τ(A[i]) として、時間計算量は
     * O(n√V + D + V log V + sum の合計)、追加領域は O(V + D)
     * (sum 内部の使用領域を除く)。
     *
     * @throws NullPointerException     A または sum が null の場合
     * @throws IllegalArgumentException A に 1 未満の要素がある場合
     * @throws ArithmeticException      max(A) + 2 または D が int に収まらない場合
     */
    public static long[] gcdDistribution(int[] A, DivisorSum sum) {
        Objects.requireNonNull(A, "A");
        Objects.requireNonNull(sum, "sum");

        int max = 0;
        for (int a : A) {
            if (a < 1) {
                throw new IllegalArgumentException(
                    "All elements of A must be positive."
                );
            }
            max = Math.max(max, a);
        }

        if (A.length == 0) {
            return new long[1];
        }

        // offset[d + 1] に、まず d の倍数である要素数を数える。
        int[] offset = new int[Math.addExact(max, 2)];

        for (int a : A) {
            for (int d = 1; d <= a / d; d++) {
                if (a % d != 0) {
                    continue;
                }

                offset[d + 1]++;

                int e = a / d;
                if (e != d) {
                    offset[e + 1]++;
                }
            }
        }

        // d 用の区間を [offset[d], offset[d + 1]) にする。
        // 全区間の長さが int に収まらなければ例外。
        for (int d = 1; d <= max; d++) {
            offset[d + 1] += offset[d];
        }

        int[] list = new int[offset[max + 1]];
        int[] cursor = Arrays.copyOf(offset, max + 1);

        // i を昇順に追加するので、各区間内の添字も昇順になる。
        for (int i = 0; i < A.length; i++) {
            int a = A[i];

            for (int d = 1; d <= a / d; d++) {
                if (a % d != 0) {
                    continue;
                }

                list[cursor[d]++] = i;

                int e = a / d;
                if (e != d) {
                    list[cursor[e]++] = i;
                }
            }
        }

        long[] C = new long[max + 1];

        // F(d) = Σ_{k: d | k} C[k] を降順に反転する。
        for (int d = max; d >= 1; d--) {
            long value = sum.apply(
                d,
                list,
                offset[d],
                offset[d + 1]
            );

            // long を使い、2 * d や m + d の int オーバーフローを防ぐ。
            for (long m = 2L * d; m <= max; m += d) {
                value -= C[(int) m];
            }

            C[d] = value;
        }

        return C;
    }
    
    
    public static long[] gcdDistributionMod(int[] A, DivisorSum sum, long mod) {
        Objects.requireNonNull(A, "A");
        Objects.requireNonNull(sum, "sum");
        if (mod < 1) {
            throw new IllegalArgumentException("mod must be positive.");
        }

        int max = 0;
        for (int a : A) {
            if (a < 1) {
                throw new IllegalArgumentException(
                    "All elements of A must be positive."
                );
            }
            max = Math.max(max, a);
        }

        if (A.length == 0) {
            return new long[1];
        }

        // offset[d + 1] に、まず d の倍数である要素数を数える。
        int[] offset = new int[Math.addExact(max, 2)];

        for (int a : A) {
            for (int d = 1; d <= a / d; d++) {
                if (a % d != 0) {
                    continue;
                }

                offset[d + 1] = Math.incrementExact(offset[d + 1]);

                int e = a / d;
                if (e != d) {
                    offset[e + 1] = Math.incrementExact(offset[e + 1]);
                }
            }
        }

        // d 用の区間を [offset[d], offset[d + 1]) にする。
        for (int d = 1; d <= max; d++) {
            offset[d + 1] = Math.addExact(
                offset[d + 1],
                offset[d]
            );
        }

        int[] list = new int[offset[max + 1]];
        int[] cursor = Arrays.copyOf(offset, max + 1);

        // i を昇順に追加するので、各区間内の添字も昇順になる。
        for (int i = 0; i < A.length; i++) {
            int a = A[i];

            for (int d = 1; d <= a / d; d++) {
                if (a % d != 0) {
                    continue;
                }

                list[cursor[d]++] = i;

                int e = a / d;
                if (e != d) {
                    list[cursor[e]++] = i;
                }
            }
        }

        long[] C = new long[max + 1];

        // F(d) = Σ_{k: d | k} C[k] (mod) を降順に反転する。
        for (int d = max; d >= 1; d--) {
            long value = Math.floorMod(
                sum.apply(
                    d,
                    list,
                    offset[d],
                    offset[d + 1]
                ),
                mod
            );

            for (long m = 2L * d; m <= max; m += d) {
                value -= C[(int) m];
                if (value < 0) {
                    value += mod;
                }
            }

            C[d] = value;
        }

        return C;
    }
    

	/**
	 * 未テスト
	 *
	 * 添字の順序関係 i <= j を考慮した最大公約数畳み込みを計算します。
	 *
	 * 長さが等しい配列 a, b（ただし a[0] = b[0] = 0）に対し、
	 * 各 k について以下の値を満たす配列 c を返します。
	 * c[k] = sum_(k = gcd(i, j), i <= j) a[i] * b[j]
	 *
	 * 計算量: O(N log N)
	 *
	 * @param a 長さ N の配列（a[0] = 0）
	 * @param b 長さ N の配列（b[0] = 0）
	 * @return 畳み込み結果の配列 c
	 */
	public static long[] gcdConvolutionOrdered(long[] a, long[] b) {
		if (a[0] != 0 || b[0] != 0) throw new AssertionError();
		if (a.length != b.length) throw new AssertionError();
		int n = a.length;
		int[] A = new int[n];
		int[] B = new int[n];
		for (int i = 0; i < n; i++) {
			A[i] = i == 0 ? 1 : i;
			B[i] = i == 0 ? 1 : i;
		}
		return gcdConvolutionOrdered(A, B, a, b);
	}

	/**
	 * 未テスト
	 *
	 * 添字の順序関係 i <= j を考慮した法 mod における最大公約数畳み込みを計算します。
	 *
	 * 長さが等しい配列 a, b（ただし a[0] = b[0] = 0）に対し、
	 * 各 k について以下の値を満たす配列 c を返します。
	 * c[k] = (sum_(k = gcd(i, j), i <= j) a[i] * b[j]) mod mod
	 *
	 * 計算量: O(N log N)
	 *
	 * @param a   長さ N の配列（a[0] = 0）
	 * @param b   長さ N の配列（b[0] = 0）
	 * @param mod 法
	 * @return 畳み込み結果 of 配列 c
	 */
	public static long[] gcdConvolutionOrdered(long[] a, long[] b, long mod) {
		if (a[0] != 0 || b[0] != 0) throw new AssertionError();
		if (a.length != b.length) throw new AssertionError();
		int n = a.length;
		int[] A = new int[n];
		int[] B = new int[n];
		for (int i = 0; i < n; i++) {
			A[i] = i == 0 ? 1 : i;
			B[i] = i == 0 ? 1 : i;
		}
		return gcdConvolutionOrdered(A, B, a, b, mod);
	}

	/**
	 * 未テスト
	 *
	 * 添字の順序関係 i <= j を考慮した最大公約数畳み込みの転置を計算します。
	 *
	 * 長さが等しい配列 f, h（ただし f[0] = h[0] = 0）に対し、
	 * 各 j について以下の値を満たす配列 d を返します。
	 * d[j] = sum_(i <= j) f[i] * h[gcd(i, j)]
	 *
	 * 計算量: O(N log N)
	 *
	 * @param f 長さ N の配列（f[0] = 0）
	 * @param h 長さ N の配列（h[0] = 0）
	 * @return 転置畳み込み結果の配列 d
	 */
	public static long[] gcdConvolutionOrderedTranspose(long[] f, long[] h) {
		if (f[0] != 0 || h[0] != 0) throw new AssertionError();
		if (f.length != h.length) throw new AssertionError();
		int n = f.length;
		int[] A = new int[n];
		int[] B = new int[n];
		for (int i = 0; i < n; i++) {
			A[i] = i == 0 ? 1 : i;
			B[i] = i == 0 ? 1 : i;
		}
		return gcdConvolutionOrderedTranspose(A, B, f, h);
	}

	/**
	 * 未テスト
	 *
	 * 添字の順序関係 i <= j を考慮した法 mod における最大公約数畳み込みの転置を計算します。
	 *
	 * 長さが等しい配列 f, h（ただし f[0] = h[0] = 0）に対し、
	 * 各 j について以下の値を満たす配列 d を返します。
	 * d[j] = (sum_(i <= j) f[i] * h[gcd(i, j)]) mod mod
	 *
	 * 計算量: O(N log N)
	 *
	 * @param f   長さ N の配列（f[0] = 0）
	 * @param h   長さ N の配列（h[0] = 0）
	 * @param mod 法
	 * @return 転置畳み込み結果 of 配列 d
	 */
	public static long[] gcdConvolutionOrderedTranspose(long[] f, long[] h, long mod) {
		if (f[0] != 0 || h[0] != 0) throw new AssertionError();
		if (f.length != h.length) throw new AssertionError();
		int n = f.length;
		int[] A = new int[n];
		int[] B = new int[n];
		for (int i = 0; i < n; i++) {
			A[i] = i == 0 ? 1 : i;
			B[i] = i == 0 ? 1 : i;
		}
		return gcdConvolutionOrderedTranspose(A, B, f, h, mod);
	}

	/**
	 * 未テスト
	 *
	 * 配列 A, B に対し、添字の順序関係 i <= j を考慮した一般化最大公約数畳み込みを計算します。
	 *
	 * 各 k について以下の値を満たす配列 C を返します。
	 * C[k] = sum_(i <= j, gcd(A[i], B[j]) = k) f[i] * g[j]
	 *
	 * 計算量: O((N + V) log V)
	 *
	 * @param A 配列 A
	 * @param B 配列 B
	 * @param f 配列 f
	 * @param g 配列 g
	 * @return 畳み込み結果の配列 C
	 */
	public static long[] gcdConvolutionOrdered(int[] A, int[] B, long[] f, long[] g) {
		if (A.length != B.length || A.length != f.length || A.length != g.length) {
			throw new AssertionError();
		}
		int n = A.length;
		int V = 0;
		for (int x : A) V = Math.max(V, x);
		for (int x : B) V = Math.max(V, x);

		int[] countA = new int[V + 1];
		int[] countB = new int[V + 1];
		for (int i = 0; i < n; i++) {
			int valA = A[i];
			if (valA > 0) {
				for (int d = 1; d * d <= valA; d++) {
					if (valA % d == 0) {
						countA[d]++;
						if (d * d != valA) countA[valA / d]++;
					}
				}
			}
			int valB = B[i];
			if (valB > 0) {
				for (int d = 1; d * d <= valB; d++) {
					if (valB % d == 0) {
						countB[d]++;
						if (d * d != valB) countB[valB / d]++;
					}
				}
			}
		}

		int[] offsetA = new int[V + 2];
		int[] offsetB = new int[V + 2];
		for (int d = 1; d <= V; d++) {
			offsetA[d + 1] = offsetA[d] + countA[d];
			offsetB[d + 1] = offsetB[d] + countB[d];
		}
		int[] listA = new int[offsetA[V + 1]];
		int[] listB = new int[offsetB[V + 1]];
		int[] curA = offsetA.clone();
		int[] curB = offsetB.clone();
		for (int i = 0; i < n; i++) {
			int valA = A[i];
			if (valA > 0) {
				for (int d = 1; d * d <= valA; d++) {
					if (valA % d == 0) {
						listA[curA[d]++] = i;
						if (d * d != valA) listA[curA[valA / d]++] = i;
					}
				}
			}
			int valB = B[i];
			if (valB > 0) {
				for (int d = 1; d * d <= valB; d++) {
					if (valB % d == 0) {
						listB[curB[d]++] = i;
						if (d * d != valB) listB[curB[valB / d]++] = i;
					}
				}
			}
		}

		long[] S = new long[V + 1];
		for (int d = 1; d <= V; d++) {
			int ptrA = offsetA[d];
			int endA = offsetA[d + 1];
			int ptrB = offsetB[d];
			int endB = offsetB[d + 1];
			long sumF = 0;
			long sum = 0;
			while (ptrB < endB) {
				int j = listB[ptrB];
				while (ptrA < endA && listA[ptrA] <= j) {
					sumF += f[listA[ptrA]];
					ptrA++;
				}
				sum += sumF * g[j];
				ptrB++;
			}
			S[d] = sum;
		}

		Sieve.expandPrimes(V + 1);
		for (int p = 2; p <= V; p++) {
			if (Sieve.isPrime(p)) {
				for (int j = 1; p * j <= V; j++) {
					S[j] -= S[p * j];
				}
			}
		}

		return S;
	}

	/**
	 * 未テスト
	 *
	 * 配列 A, B に対し、法 mod における添字の順序関係 i <= j を考慮した一般化最大公約数畳み込みを計算します。
	 *
	 * 各 k について以下の値を満たす配列 C を返します。
	 * C[k] = (sum_(i <= j, gcd(A[i], B[j]) = k) f[i] * g[j]) mod mod
	 *
	 * 計算量: O((N + V) log V)
	 *
	 * @param A   配列 A
	 * @param B   配列 B
	 * @param f   配列 f
	 * @param g   配列 g
	 * @param mod 法
	 * @return 畳み込み結果の配列 C
	 */
	public static long[] gcdConvolutionOrdered(int[] A, int[] B, long[] f, long[] g, long mod) {
		if (A.length != B.length || A.length != f.length || A.length != g.length) {
			throw new AssertionError();
		}
		int n = A.length;
		int V = 0;
		for (int x : A) V = Math.max(V, x);
		for (int x : B) V = Math.max(V, x);

		int[] countA = new int[V + 1];
		int[] countB = new int[V + 1];
		for (int i = 0; i < n; i++) {
			int valA = A[i];
			if (valA > 0) {
				for (int d = 1; d * d <= valA; d++) {
					if (valA % d == 0) {
						countA[d]++;
						if (d * d != valA) countA[valA / d]++;
					}
				}
			}
			int valB = B[i];
			if (valB > 0) {
				for (int d = 1; d * d <= valB; d++) {
					if (valB % d == 0) {
						countB[d]++;
						if (d * d != valB) countB[valB / d]++;
					}
				}
			}
		}

		int[] offsetA = new int[V + 2];
		int[] offsetB = new int[V + 2];
		for (int d = 1; d <= V; d++) {
			offsetA[d + 1] = offsetA[d] + countA[d];
			offsetB[d + 1] = offsetB[d] + countB[d];
		}
		int[] listA = new int[offsetA[V + 1]];
		int[] listB = new int[offsetB[V + 1]];
		int[] curA = offsetA.clone();
		int[] curB = offsetB.clone();
		for (int i = 0; i < n; i++) {
			int valA = A[i];
			if (valA > 0) {
				for (int d = 1; d * d <= valA; d++) {
					if (valA % d == 0) {
						listA[curA[d]++] = i;
						if (d * d != valA) listA[curA[valA / d]++] = i;
					}
				}
			}
			int valB = B[i];
			if (valB > 0) {
				for (int d = 1; d * d <= valB; d++) {
					if (valB % d == 0) {
						listB[curB[d]++] = i;
						if (d * d != valB) listB[curB[valB / d]++] = i;
					}
				}
			}
		}

		long[] S = new long[V + 1];
		for (int d = 1; d <= V; d++) {
			int ptrA = offsetA[d];
			int endA = offsetA[d + 1];
			int ptrB = offsetB[d];
			int endB = offsetB[d + 1];
			long sumF = 0;
			long sum = 0;
			while (ptrB < endB) {
				int j = listB[ptrB];
				while (ptrA < endA && listA[ptrA] <= j) {
					sumF = (sumF + (f[listA[ptrA]] % mod + mod)) % mod;
					ptrA++;
				}
				long gj = (g[j] % mod + mod) % mod;
				sum = (sum + sumF * gj) % mod;
				ptrB++;
			}
			S[d] = sum;
		}

		Sieve.expandPrimes(V + 1);
		for (int p = 2; p <= V; p++) {
			if (Sieve.isPrime(p)) {
				for (int j = 1; p * j <= V; j++) {
					S[j] = (S[j] - S[p * j]) % mod;
					if (S[j] < 0) {
						S[j] += mod;
					}
				}
			}
		}

		return S;
	}

	/**
	 * 未テスト
	 *
	 * 配列 A, B に対し、添字の順序関係 i <= j を考慮した一般化最大公約数畳み込みの転置を計算します。
	 *
	 * 各 j について以下の値を満たす配列 D を返します。
	 * D[j] = sum_(i <= j) f[i] * h[gcd(A[i], B[j])]
	 *
	 * 計算量: O((N + V) log V)
	 *
	 * @param A 配列 A
	 * @param B 配列 B
	 * @param f 配列 f
	 * @param h 配列 h
	 * @return 転置畳み込み結果の配列 D
	 */
	public static long[] gcdConvolutionOrderedTranspose(int[] A, int[] B, long[] f, long[] h) {
		if (A.length != B.length || A.length != f.length) {
			throw new AssertionError();
		}
		int n = A.length;
		int V = 0;
		for (int x : A) V = Math.max(V, x);
		for (int x : B) V = Math.max(V, x);
		if (h.length < V + 1) {
			throw new AssertionError();
		}

		DivisorsCSR.expand(V);

		/*
		 * coeff は divisor Möbius inversion:
		 *
		 * h[x] = sum_{d | x} coeff[d].
		 *
		 * divisorList は昇順なので、
		 * x 自身は区間の最後にある。
		 */
		long[] coeff = Arrays.copyOf(h, V + 1);

		for (int x = 1; x <= V; x++) {
			int l = DivisorsCSR.offset[x];
			int r = DivisorsCSR.offset[x + 1];

			// 最後の要素 x 自身を除く
			for (int k = l; k + 1 < r; k++) {
				coeff[x] -= coeff[DivisorsCSR.list[k]];
			}
		}

		/*
		 * sum[d]
		 * = sum_{i <= 現在位置, d | A[i]} f[i]
		 */
		long[] sum = new long[V + 1];
		long[] D = new long[n];

		for (int j = 0; j < n; j++) {
			int a = A[j];
			int b = B[j];
			long fj = f[j];

			/*
			 * A[j] == B[j] なら、
			 * update と query を同じ divisor loop で処理できる。
			 *
			 * 今回の gcdConvolutionOrderedTranspose(A, A, ...)
			 * は常にこちらに入る。
			 */
			if (a > 0 && a == b) {
				long ret = 0;

				int l = DivisorsCSR.offset[a];
				int r = DivisorsCSR.offset[a + 1];

				for (int k = l; k < r; k++) {
					int d = DivisorsCSR.list[k];

					long s = sum[d] + fj;
					sum[d] = s;

					ret += s * coeff[d];
				}

				D[j] = ret;
				continue;
			}

			/*
			 * 先に A[j] を登録することで i <= j。
			 */
			if (a > 0) {
				int l = DivisorsCSR.offset[a];
				int r = DivisorsCSR.offset[a + 1];

				for (int k = l; k < r; k++) {
					sum[DivisorsCSR.list[k]] += fj;
				}
			}

			if (b > 0) {
				long ret = 0;

				int l = DivisorsCSR.offset[b];
				int r = DivisorsCSR.offset[b + 1];

				for (int k = l; k < r; k++) {
					int d = DivisorsCSR.list[k];
					ret += sum[d] * coeff[d];
				}

				D[j] = ret;
			}
		}

		return D;
	}

	/**
	 * 未テスト
	 *
	 * 配列 A, B に対し、法 mod における添字の順序関係 i <= j を考慮した一般化最大公約数畳み込みの転置を計算します。
	 *
	 * 各 j について以下の値を満たす配列 D を返します。
	 * D[j] = (sum_(i <= j) f[i] * h[gcd(A[i], B[j])]) mod mod
	 *
	 * 計算量: O((N + V) log V)
	 *
	 * @param A   配列 A
	 * @param B   配列 B
	 * @param f   配列 f
	 * @param h   配列 h
	 * @param mod 法
	 * @return 転置畳み込み結果の配列 D
	 */
	public static long[] gcdConvolutionOrderedTranspose(int[] A, int[] B, long[] f, long[] h, long mod) {
		//https://atcoder.jp/contests/arc185/submissions/78182835
		if (A.length != B.length || A.length != f.length) {
			throw new AssertionError();
		}
		int n = A.length;
		int V = 0;
		for (int x : A) V = Math.max(V, x);
		for (int x : B) V = Math.max(V, x);
		if (h.length < V + 1) {
			throw new AssertionError();
		}

		DivisorsCSR.expand(V);

		long[] coeff = new long[V + 1];
		for (int i = 0; i <= V; i++) {
			coeff[i] = (h[i] % mod + mod) % mod;
		}

		for (int x = 1; x <= V; x++) {
			int l = DivisorsCSR.offset[x];
			int r = DivisorsCSR.offset[x + 1];

			for (int k = l; k + 1 < r; k++) {
				coeff[x] -= coeff[DivisorsCSR.list[k]];
			}
			coeff[x] %= mod;
			if (coeff[x] < 0) {
				coeff[x] += mod;
			}
		}

		long[] sum = new long[V + 1];
		long[] D = new long[n];

		for (int j = 0; j < n; j++) {
			int a = A[j];
			int b = B[j];
			long fj = (f[j] % mod + mod) % mod;

			if (a > 0 && a == b) {
				long ret = 0;

				int l = DivisorsCSR.offset[a];
				int r = DivisorsCSR.offset[a + 1];

				for (int k = l; k < r; k++) {
					int d = DivisorsCSR.list[k];

					long s = sum[d] + fj;
					if (s >= mod) s -= mod;
					sum[d] = s;

					ret = (ret + s * coeff[d]) % mod;
				}

				D[j] = ret;
				continue;
			}

			if (a > 0) {
				int l = DivisorsCSR.offset[a];
				int r = DivisorsCSR.offset[a + 1];

				for (int k = l; k < r; k++) {
					int d = DivisorsCSR.list[k];
					long s = sum[d] + fj;
					if (s >= mod) s -= mod;
					sum[d] = s;
				}
			}

			if (b > 0) {
				long ret = 0;

				int l = DivisorsCSR.offset[b];
				int r = DivisorsCSR.offset[b + 1];

				for (int k = l; k < r; k++) {
					int d = DivisorsCSR.list[k];
					ret = (ret + sum[d] * coeff[d]) % mod;
				}

				D[j] = ret;
			}
		}

		return D;
	}
    
    /**
     * 未テスト
     * c[k] = Σ[k = gcd(i, j)] a[i]b[j]
     * @param a
     * @param b
     * @param mod
     * @return
     */
    public static long[] gcdConvolution(long[] a, long[] b, long mod) {
    	//https://judge.yosupo.jp/submission/370196
    	if (a[0] !=0 || b[0] != 0) throw new AssertionError();
    	if (a.length != b.length) throw new AssertionError();
    	int n = a.length;
    	long[] a2 = supsetZeta(a, (x, y) -> (x + y) % mod);
    	long[] b2 = supsetZeta(b, (x, y) -> (x + y) % mod);
    	for (int i = 1; i < n; i++) {
			a2[i] = a2[i] * b2[i] % mod;
		}
    	return supsetMoebius(a2, mod);
    }
    
    /**
     * 未テスト
     * c[k] = Σ[k = lcm(i, j)] a[i]b[j]
     * @param a
     * @param b
     * @return
     */
    public static long[] lcmConvolution(long[] a, long[] b) {
    	if (a[0] !=0 || b[0] != 0) throw new AssertionError();
    	if (a.length != b.length) throw new AssertionError();
    	int n = a.length;
    	long[] a2 = zeta(a);
    	long[] b2 = zeta(b);
    	for (int i = 1; i < n; i++) {
			a2[i] *= b2[i];
		}
    	return moebius(a2);
    }
    
    /**
     * c[k] = Σ[k = lcm(i, j)] a[i]b[j]
     * @param a
     * @param b
     * @param mod
     * @return
     */
    public static long[] lcmConvolution(long[] a, long[] b, long mod) {
    	//https://judge.yosupo.jp/submission/370202
    	if (a[0] !=0 || b[0] != 0) throw new AssertionError();
    	if (a.length != b.length) throw new AssertionError();
    	int n = a.length;
    	long[] a2 = zeta(a, (x, y) -> (x + y) % mod);
    	long[] b2 = zeta(b, (x, y) -> (x + y) % mod);
    	for (int i = 1; i < n; i++) {
			a2[i] = a2[i] * b2[i] % mod;
		}
    	return moebius(a2, mod);
    }

    public static long[] mul(long[] a, long[] b) {
    	if (a[0] !=0 || b[0] != 0) throw new AssertionError();
    	long[]ret=new long[Math.max(a.length, b.length)];
    	for (int i = 1; i < a.length; i++) {
    		for (int j = 1; j <= (ret.length - 1) / i && j < b.length; j++) {
				ret[i * j] += a[i] * b[j];
			}
		}
    	return ret;
    }
    
    public static long[] mul(long[] a, long[] b, long mod) {
    	if (a[0] !=0 || b[0] != 0) throw new AssertionError();
    	long[]ret=new long[Math.max(a.length, b.length)];
    	for (int i = 1; i < a.length; i++) {
    		for (int j = 1; j <= (ret.length - 1) / i && j < b.length; j++) {
				ret[i * j] += a[i] * b[j];
				ret[i * j] %= mod;
			}
		}
    	return ret;
    }
    
    /**
     * O(n log n)
     * @param a
     * @param mod
     * @return
     */
    public static long[] inv(long[] a, long mod) {
    	Fp mo=new Fp(mod);
    	if (a[0] != 0) throw new AssertionError();
    	if (a[1] == 0) throw new AssertionError();
    	long[] b=new long[a.length];
    	long ia = mo.inv(a[1]);
    	b[1] = ia;
    	for (int i = 1; i + 1 < a.length; i++) {
    		//b[i]まで確定済み
    		for (int j = 2; i * j < a.length; j++) {
				b[i * j] -= a[j] * b[i];
				b[i * j] = mo.reduce(b[i * j]);
    		}
    		b[i + 1] = mo.reduce(b[i + 1] * ia);
    		//k ≠ 1 のとき 0 = ∑ a[u] b[v] for uv = k
    		//           0 = a[1]b[k] + ∑ a[u] b[v] for uv = k and u ≠ 1
    	}
    	return b;
    }
    
    /**
     * 
     * @param a
     * @param mod
     * @return
     */
    public static long[] log(long[] a, long mod) {
    	//https://atcoder.jp/contests/abc428/submissions/70321995
    	if (a[0] != 0) throw new AssertionError();
    	if (a[1] != 1) throw new AssertionError();
    	// F'=a'/a
    	return integrate(mul(derivative(a, mod), inv(a, mod), mod), mod);
    }
    
    public static long[] derivative(long[] a, long mod) {
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = 1; i < b.length; i++) {
    		b[i] = b[i] * Sieve.omega(i) % mod;
    	}
    	return b;
    }
    
    public static long[] integrate(long[] a, long mod) {
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = 1; i < b.length; i++) {
			b[i] = b[i] * MathUtils.modInv(Sieve.omega(i), mod) % mod;
		}
    	return b;
    }
    
    /** Computes H[0..U) where H[n] = [n^{-s}] f(G)  (H[0] = 0).
     G has length >= U, G[1] == 0 required (when U >= 2).
    */
    public static long[] compose(long[] f, long[] G, int U, long MOD) {
    	if (U <= 1) return new long[Math.max(U, 0)];
    	if (G[1] != 0) throw new IllegalArgumentException("G[1] must be 0");
    	int V = U - 1;
    	int L = 0;
    	while ((2 << L) <= V) L++;
		
    	long[] h = new long[2];
    	h[1] = L < f.length ? f[L] % MOD : 0;
    	for (int i = L - 1; i >= 0; i--) {
//    		ホーナー法で
//    		f(G) = f₀+G(f₁+G(f₂+..))
//    		として内側から計算。
//    		Hᵢ = fᵢ+GH₊₁ 
//    		と置くと [n⁻ˢ]Hᵢ は n ≤ ⌊V/2ⁱ⌋ しか必要ない
    		int N = V >> i;               
		 	long[] nh = new long[N + 1];//Hᵢ 
			int M = h.length - 1;                       
			for (int d = 2; d <= N; d++) {//GH₊₁
		        long g = G[d];
		        if (g == 0) continue;
		        int lim = Math.min(N / d, M);
		        for (int e = 1, n = d; e <= lim; e++, n += d)
		            nh[n] = (nh[n] + g * h[e]) % MOD;
		    }
			//fᵢを足す
		    nh[1] = (nh[1] + (i < f.length ? f[i] % MOD : 0)) % MOD;
		    h = nh;
    	}
		return Arrays.copyOf(h, U);
    }
    
    /**
     * 1+a+a^2+...
     * @param a
     * @param mod
     * @return
     */
    public static long[] geometricSum(long[] a, long mod) {
    	//https://atcoder.jp/contests/abc239/tasks/abc239_h (サンプルのみ)
    	if(a[0]!=0)throw new AssertionError();
    	if(a[1]==1)throw new AssertionError();
    	long[]b=Arrays.copyOf(a, a.length);
    	for (int i = 2; i < a.length; i++) {
			b[i]=mod-a[i];
		}
    	b[1]=(1+mod-a[1])%mod;
    	if(b[1]==1)
    		return inv(b, mod);
    	else {
    		long invB1=MathUtils.modInv(b[1], mod);
    		for (int i = 0; i < b.length; i++) {
				b[i]= invB1 * b[i] %mod;
			}
    		long[] ret=inv(b, mod);
    		for (int i = 0; i < ret.length; i++) {
				ret[i]=ret[i]*invB1%mod;
			}
    		return ret;
    	}
    }
    
    /**
     * 数論的関数 a のディリクレ逆元 b(a * b = δ) の累積和を求めます。
     *
     * <p>N = {@code sumA.getN()} とし、x ∈ {⌊N/k⌋ : 1 ≤ k ≤ N} について、
     * 入力 {@code sumA} は A(x) = Σ[n=1..x] a(n) を保持しているものとします。
     * このとき、戻り値は B(x) = Σ[n=1..x] b(n) を同じ x について保持します。
     * ここで b は次を満たす関数で、δ(1) = 1、δ(n) = 0 (n ≥ 2) です。
     * <pre>
     * Σ[xy=n] a(x) b(y) = δ(n)    (n ≥ 1)
     * </pre>
     * 計算はすべて mod を法として行い、戻り値の各要素は [0, mod) の範囲です。
     *
     * <p>a(1) = {@code sumA.getByQuotient(1)} は mod を法として可逆である必要があります。
     *
     * <p><b>注意:</b> 引数 {@code sumA} は破壊的に変更されます。
     * 呼び出し後の各要素は、元の値に a(1) の逆元を掛けて mod で割った余りになります。
     * 元の値が必要な場合は、事前にコピーしてください。
     * 時間 O(N^{3/4})、空間 O(√N) 
     * @param sumA a の累積和 A(⌊N/k⌋) (各要素は [0, mod))。呼び出しにより内容が書き換わります。
     * @param mod  法 (素数)
     * @return b = a^(-1) の累積和 B(⌊N/k⌋) mod {@code mod}。N は {@code sumA} と同じです。
     */
    public static ArrayOnQuotient prefixSumOfInv(ArrayOnQuotient sumA, long mod) {
    	//https://atcoder.jp/contests/abc239/submissions/74378739
    	//https://judge.yosupo.jp/problem/dirichlet_inverse_and_prefix_sums
    	// b =  a ^ -1 を求める。a(1) = 1 と仮定する。
    	// δ = a * b より
    	// 1 = a(1) b(1)
    	// 0 = a(n) b(1) + Σ[xy=n,y≠1]a(x)b(y)
    	// よって
    	// b(n) =  1 - Σ[xy=n,y≠1]a(x)b(y)
    	
    	// ∑[n=1..N] b(n) 
    	// = 1 - Σ[n=1..N]Σ[xy=n,x≠1]a(x)b(y)
    	// = 1 - Σ[1 <= xy <= N,x≠1]a(x)b(y)
    	// = 1 - Σ[x=2..N]a(x)∑[y=1..N/x]b(y)
    	
    	// k <= N / x < k + 1
    	//  N / (k + 1) < x <= N / k
    	// より x ∈ {[N/k] : k ∈ {1,2,..,n}} に対する
    	// ∑[i=1..x] a(i) が必要。
    	
    	
    	long n=sumA.getN();
    	
    	long a1 = sumA.getByQuotient(1);
    	long ia1 = MathUtils.modInv(a1, mod);
    	for (var range:Itertools.floorRange(n)) {
    		sumA.setByQuotient(range.quotient(), sumA.getByQuotient(range.quotient()) * ia1 % mod);
    	}
    	int sqrtn = (int)MathUtils.sqrt(sumA.getN());
    	int threshold = (int) (n / (sqrtn + 1));
    	long[] a = sumA.rawArray();
    	long[] b = new long[a.length];
    	for (long q = 1; q <= n; q = n / (n / (q + 1))) {
            // ∑[n=1..range.quotient()] b(n) を求める
            long sum = 1;
            for (long p = 1; p <= q; p = q / (q / (p + 1))) {
                // 1 - Σ[x=2..N]a(x)∑[y=1..N/x]b(y) の N/x を p とした場合
            	long lower = q / (p + 1) + 1;
            	long upper = q / p;
            	// 閉区間[lower, upper]を考える。
            	lower = Math.max(lower, 2);
            	if (lower <= upper) {
            		long u = b[(int)(p <= threshold ? (b.length - p) : (n / p - 1))];//sumB.getByQuotient(p)
            		long v = a[(int)(upper <= threshold ? (a.length - upper) : (n / upper - 1))] - a[(int)(lower - 1 <= threshold ? (a.length - lower + 1) : (n / (lower - 1) - 1))];
            		sum = (sum - u * v) % mod;
            	}
                if (p == q) break;
            }
            if (sum < 0) {
                sum += mod;
            }
            b[(int)(q <= threshold ? (b.length - q) : (n / q - 1))] = sum;
            if (n == q) break;
        }
    	for (int i = 0; i < b.length; i++) {
			b[i] = b[i] * ia1 % mod;
		}
    	var sumB=new ArrayOnQuotient(n);
    	sumB.data = b;
    	return sumB;
    }
    
    
    
    /**
     * C = A * B（ディリクレ畳み込み）の累積和を mod で求める。
     * sumA と sumB は同じ n に対する累積和で、各値は [0, mod) とする。
     * 入力配列は変更しない。
     */
    public static ArrayOnQuotient prefixSumOfConvolution(ArrayOnQuotient sumA, ArrayOnQuotient sumB, long mod) {
        long n = sumA.getN();
        if (((n <= 0) || (sumB.getN() != n)) || (mod <= 0)) {
            throw new java.lang.IllegalArgumentException("同じ正の n と正の mod が必要です");
        }
        long sqrtN = MathUtils.sqrt(n);
        // K = floor(cbrt(n))。立方を直接計算しない。
        long lo = 1;
        long hi = sqrtN + 1;
        while ((hi - lo) > 1) {
            long mid = lo + ((hi - lo) / 2);
            if (mid <= ((n / mid) / mid)) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        long cutoffLong = lo * lo;
        if (cutoffLong >= java.lang.Integer.MAX_VALUE) {
            throw new java.lang.IllegalArgumentException("K^2 + 1 が Java の配列長の上限を超えます");
        }
        int k = ((int) (lo));
        int cutoff = ((int) (cutoffLong));
        int root = ((int) (sqrtN));
        long[] ap = sumA.rawArray();
        long[] bp = sumB.rawArray();
        long[] a = new long[root + 1];
        long[] b = new long[root + 1];
        // sqrt(n) 以下の係数を累積和の差分で復元する。
        long prevA = 0;
        long prevB = 0;
        for (int i = 1; i <= root; i++) {
            int idx = sumA.idFromQuotient(i);
            long currA = ap[idx];
            long currB = bp[idx];
            a[i] = currA - prevA;
            b[i] = currB - prevB;
            if (a[i] < 0) {
                a[i] += mod;
            }
            if (b[i] < 0) {
                b[i] += mod;
            }
            prevA = currA;
            prevB = currB;
        }

        var sumC = new ArrayOnQuotient(n);

        // i, j <= K の寄与を、積の範囲 [0, cutoff] をブロックに区切って集計する。
        // 累積和 p[x] は x が商の値 (floor(n/d)) のときだけ sumC に保存する。
        final int BLOCK = 1 << 20;
        final int blockSize = Math.min(BLOCK, cutoff + 1);
        long[] blk = new long[blockSize];
        long run = 0;
        long nextX = 1; // 次に保存すべき商 x（昇順）。x=1 は常に商。
        for (int L = 0; L <= cutoff; L += blockSize) {
            int R = Math.min(cutoff + 1, L + blockSize); // [L, R)
            java.util.Arrays.fill(blk, 0, R - L, 0L);
            for (int i = 1; i <= k; i++) {
                int jlo = Math.max(1, (L + i - 1) / i);
                int jhi = Math.min(k, (R - 1) / i);
                long ai = a[i];
                for (int j = jlo; j <= jhi; j++) {
                    int pos = i * j - L;
                    blk[pos] = (blk[pos] + ai * b[j]) % mod;
                }
            }
            for (int t = L; t < R; t++) {
                run += blk[t - L];
                if (run >= mod) {
                    run -= mod;
                }
                if (t == nextX) {
                    sumC.setByQuotient(t, run);
                    // 次に大きい商。x = n のときは終端。
                    nextX = (t >= n) ? Long.MAX_VALUE : n / (n / (t + 1L));
                }
            }
        }

        int kIdx = sumA.idFromQuotient(k);
        long aAtK = ap[kIdx];
        long bAtK = bp[kIdx];
        for (long d = 1; ;) {
            long x = n / d;
            long total;
            if (x <= cutoff) {
                total = sumC.getByQuotient(x); // i, j <= K の寄与（上で保存済み）
                // 片方の添字が K を超える項だけを加える。
                int limit = ((int) (x / (k + 1L)));
                for (int i = 1; i <= limit; i++) {
                    int idx = sumA.idFromQuotient(x / i);
                    long tailA = ap[idx] - aAtK;
                    long tailB = bp[idx] - bAtK;
                    if (tailA < 0) {
                        tailA += mod;
                    }
                    if (tailB < 0) {
                        tailB += mod;
                    }
                    total = (total + (a[i] * tailB)) % mod;
                    total = (total + (b[i] * tailA)) % mod;
                }
            } else {
                int r = ((int) (MathUtils.sqrt(x)));
                int rIdx = sumA.idFromQuotient(r);
                // 双曲線法：二重計上する長方形の寄与を先に引く。
                total = (-(ap[rIdx] * bp[rIdx])) % mod;
                if (total < 0) {
                    total += mod;
                }
                for (int i = 1; i <= r; i++) {
                    int idx = sumA.idFromQuotient(x / i);
                    total = (total + (a[i] * bp[idx])) % mod;
                    total = (total + (b[i] * ap[idx])) % mod;
                }
            }
            sumC.setByQuotient(x, total);
            if (x == 1) {
                break;
            }
            d = (n / x) + 1;
        }
        return sumC;
    }

    /**
     * 未テスト。
     * {@code f[j] = F^(j)(a)/j!} とし、{@code A(1)=a}、{@code A-aδ = S+T}
     * を添字範囲 {@code 2..floor(M^(1/4))} とその外側に分ける。
     * {@code T^4=0 (n<=M)} より
     * {@code F(A)=Σ_(r=0..3) T^r * Σ_(j=0..L-r) C(j+r,r) f[j+r] S^j},
     * {@code L=floor(log2 M)}。戻り値はこの Dirichlet 級数の累積和を
     * {@code x=floor(M/d)} 上に保持する。全演算は {@code mod} を法とする。
     *
     * <p>時間計算量: {@code O(M^(2/3) log M)}、追加領域: {@code O(M^(5/8)+sqrt(M))}。
     *
     * @param sumA {@code A(n)} の累積和 {@code Σ_(i<=n) A[i]} を商集合上に保持する配列
     * @param f {@code f[j]=F^(j)(A[1])/j!} の係数列（長さ {@code floor(log2 M)+1} 以上）
     * @param mod {@code 1<=mod<=3_000_000_000}。{@code sumA} と {@code f} の値は {@code [0,mod)}
     * @return {@code F(A)} の累積和を同じ商集合上に保持する配列
     * @throws IllegalArgumentException {@code M<=0}、法が正でない、または配列長が不足する場合
     */
    public static ArrayOnQuotient prefixSumOfTaylor(ArrayOnQuotient sumA, long[] f, long mod) {
        long n = sumA.getN();
        if (n <= 0 || mod <= 0 || mod > 3_000_000_000L) throw new IllegalArgumentException();
        int degree = 63 - Long.numberOfLeadingZeros(n);
        if (f.length <= degree) throw new IllegalArgumentException("Taylor係数が不足しています");

        int k = (int) Math.floor(Math.sqrt(Math.sqrt(n)));
        while (k + 1 <= n / (k + 1) / (k + 1) / (k + 1)) k++;
        while (k > n / k / k / k) k--;
        long denseLimitLong = (long) Math.floor(Math.pow(n, 5.0 / 8.0));
        if (denseLimitLong >= Integer.MAX_VALUE) throw new IllegalArgumentException("密計算範囲が配列長の上限を超えます");
        int denseLimit = (int) denseLimitLong;
        int root = (int) Math.sqrt(n);
        long a1 = sumA.getByQuotient(1);
        long[] aSmall = new long[Math.min(k, root) + 1];
        long prev = a1;
        for (int i = 2; i < aSmall.length; i++) {
            long cur = sumA.getByQuotient(i);
            aSmall[i] = cur - prev;
            if (aSmall[i] < 0) aSmall[i] += mod;
            prev = cur;
        }

        ArrayOnQuotient[] g = new ArrayOnQuotient[4];
        for (int r = 0; r < 4; r++) g[r] = new ArrayOnQuotient(n);
        long[] prevDenseCoefficients = new long[denseLimit + 1];
        prevDenseCoefficients[1] = 1;
        ArrayOnQuotient prevPower = new ArrayOnQuotient(n);
        for (long d = 1; ; ) {
            long x = n / d;
            prevPower.setByQuotient(x, 1);
            if (x == 1) break;
            d = n / x + 1;
        }

        for (int j = 0; j <= degree; j++) {
            for (int r = 0; r < 4 && j + r <= degree; r++) {
                long choose = 1;
                for (int t = 1; t <= r; t++) choose = choose * (j + t) / t;
                long coef = f[j + r] * choose % mod;
                for (long d = 1; ; ) {
                    long x = n / d;
                    long value = prevPower.getByQuotient(x);
                    g[r].setByQuotient(x, (g[r].getByQuotient(x) + coef * value) % mod);
                    if (x == 1) break;
                    d = n / x + 1;
                }
            }
            if (j == degree) break;

            long[] denseCoefficients = new long[denseLimit + 1];
            for (int i = 2; i <= k && i <= denseLimit; i++) {
                long ai = aSmall[i];
                if (ai == 0) continue;
                for (int m = 1; m <= denseLimit / i; m++) {
                    denseCoefficients[i * m] = (denseCoefficients[i * m] + ai * prevDenseCoefficients[m]) % mod;
                }
            }
            long[] densePrefix = denseCoefficients.clone();
            for (int i = 1; i <= denseLimit; i++) densePrefix[i] = (densePrefix[i] + densePrefix[i - 1]) % mod;

            ArrayOnQuotient power = new ArrayOnQuotient(n);
            for (long d = 1; ; ) {
                long x = n / d;
                long value;
                if (x <= denseLimit) {
                    value = densePrefix[(int) x];
                } else {
                    value = 0;
                    for (int i = 2; i <= k && i <= x; i++) {
                        value = (value + aSmall[i] * prevPower.getByQuotient(x / i)) % mod;
                    }
                }
                power.setByQuotient(x, value);
                if (x == 1) break;
                d = n / x + 1;
            }
            prevDenseCoefficients = denseCoefficients;
            prevPower = power;
        }

        ArrayOnQuotient t = sumA.copy();
        for (long d = 1; ; ) {
            long x = n / d;
            long smallPrefix = 0;
            for (int i = 2; i < aSmall.length && i <= x; i++) smallPrefix = (smallPrefix + aSmall[i]) % mod;
            long value = t.getByQuotient(x) - a1 - smallPrefix;
            value %= mod;
            if (value < 0) value += mod;
            t.setByQuotient(x, value);
            if (x == 1) break;
            d = n / x + 1;
        }
        ArrayOnQuotient result = g[3];
        for (int r = 2; r >= 0; r--) {
            result = prefixSumOfConvolution(t, result, mod);
            for (int i = 0; i < result.rawArray().length; i++) {
                result.rawArray()[i] = (result.rawArray()[i] + g[r].rawArray()[i]) % mod;
            }
        }
        return result;
    }

    
    
    
    static void tr(Object...objects) {System.out.println(Arrays.deepToString(objects));}
    
}
