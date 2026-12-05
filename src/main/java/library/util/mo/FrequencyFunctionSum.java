package library.util.mo;

import java.util.function.LongUnaryOperator;

/**
 * 
 * 多項式fと整数列Aが与える。
 * A[l:r)に対して、sum_i f(#{i : i　in A[l:r)}) を求める。 
 */
public class FrequencyFunctionSum extends MoCursor<Long> {
	//https://atcoder.jp/contests/abc293/submissions/70357331
	//https://atcoder.jp/contests/abc242/submissions/81245423
	int[] A;
	long[] cnt;
	long ret = 0;
	LongUnaryOperator f;

	public FrequencyFunctionSum(int[] A, LongUnaryOperator f) {
		this.A = A;
		this.f = f;
		int max = 0;
		for (int x : A) {
			if (x > max) max = x;
		}
		cnt = new long[max + 1];
	}

	@Override
	public void addLeft(int i) {
		ret -= f.applyAsLong(cnt[A[i]]);
		cnt[A[i]]++;
		ret += f.applyAsLong(cnt[A[i]]);
	}

	@Override
	public void addRight(int i) {
		ret -= f.applyAsLong(cnt[A[i]]);
		cnt[A[i]]++;
		ret += f.applyAsLong(cnt[A[i]]);
	}

	@Override
	public void popLeft(int i) {
		ret -= f.applyAsLong(cnt[A[i]]);
		cnt[A[i]]--;
		ret += f.applyAsLong(cnt[A[i]]);
	}

	@Override
	public void popRight(int i) {
		ret -= f.applyAsLong(cnt[A[i]]);
		cnt[A[i]]--;
		ret += f.applyAsLong(cnt[A[i]]);
	}

	@Override
	public Long getValue(int queryId) {
		return ret;
	}
}
