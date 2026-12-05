package library.test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import library.util.poset.SubsetExtremumTransform;

public class SubsetExtremumTransformTest {
	@Test
	public void testAgainstSubsetEnumeration() {
		Random random = new Random(4815162342L);
		for (int n = 0; n <= 12; n++) {
			for (int trial = 0; trial < 100; trial++) {
				long[] x = new long[n];
				for (int i = 0; i < n; i++) x[i] = random.nextInt(41) - 20;
				Arrays.sort(x);

				long[] expectedMin = new long[n + 1];
				long[] expectedMax = new long[n + 1];
				for (int mask = 1; mask < 1 << n; mask++) {
					int size = Integer.bitCount(mask);
					long min = Long.MAX_VALUE;
					long max = Long.MIN_VALUE;
					for (int i = 0; i < n; i++) {
						if ((mask & (1 << i)) != 0) {
							min = Math.min(min, x[i]);
							max = Math.max(max, x[i]);
						}
					}
					expectedMin[size] += min;
					expectedMax[size] += max;
				}

				long[] min = SubsetExtremumTransform.subsetMinTransform(x);
				long[] max = SubsetExtremumTransform.subsetMaxTransform(x);
				assertArrayEquals(expectedMin, min);
				assertArrayEquals(expectedMax, max);
				assertArrayEquals(x, SubsetExtremumTransform.inverseSubsetMinTransform(min));
				assertArrayEquals(x, SubsetExtremumTransform.inverseSubsetMaxTransform(max));
			}
		}
	}

	@Test
	public void testModularAgainstSubsetEnumeration() {
		Random random = new Random(998244353L);
		for (long mod : new long[] {101, 998244353}) {
			for (int n = 0; n <= 12; n++) {
				long[] x = new long[n];
				for (int i = 0; i < n; i++) x[i] = random.nextInt(41) - 20;
				Arrays.sort(x);
				long[] expectedMin = new long[n + 1];
				long[] expectedMax = new long[n + 1];
				for (int mask = 1; mask < 1 << n; mask++) {
					int size = Integer.bitCount(mask);
					long min = Long.MAX_VALUE, max = Long.MIN_VALUE;
					for (int i = 0; i < n; i++) if ((mask & 1 << i) != 0) {
						min = Math.min(min, x[i]);
						max = Math.max(max, x[i]);
					}
					expectedMin[size] = Math.floorMod(expectedMin[size] + min, mod);
					expectedMax[size] = Math.floorMod(expectedMax[size] + max, mod);
				}
				long[] min = SubsetExtremumTransform.subsetMinTransform(x, mod);
				long[] max = SubsetExtremumTransform.subsetMaxTransform(x, mod);
				assertArrayEquals(expectedMin, min);
				assertArrayEquals(expectedMax, max);
				assertArrayEquals(Arrays.stream(x).map(v -> Math.floorMod(v, mod)).toArray(),
						SubsetExtremumTransform.inverseSubsetMinTransform(min, mod));
				assertArrayEquals(Arrays.stream(x).map(v -> Math.floorMod(v, mod)).toArray(),
						SubsetExtremumTransform.inverseSubsetMaxTransform(max, mod));
			}
		}
	}

	@Test
	public void testModularLengthMustBeLessThanModulus() {
		assertThrows(IllegalArgumentException.class,
				() -> SubsetExtremumTransform.subsetMinTransform(new long[5], 5));
		assertThrows(IllegalArgumentException.class,
				() -> SubsetExtremumTransform.subsetMaxTransform(new long[5], 5));
		assertThrows(IllegalArgumentException.class,
				() -> SubsetExtremumTransform.inverseSubsetMinTransform(new long[6], 5));
		assertThrows(IllegalArgumentException.class,
				() -> SubsetExtremumTransform.inverseSubsetMaxTransform(new long[6], 5));
	}
}
