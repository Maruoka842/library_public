import java.io.IOException;
import java.util.Arrays;

import library.tools.FastScanner;
import library.tools.JavaToCpp;
import library.tools.MergeFiles;
import library.tools.MyPrintWriter;
import library.util.ArrayUtils;
import library.util.graph.tree.MaxDynamicLaminarMatroid;
import library.util.graph.tree.Tree;

public class Main implements Runnable {

	public static void main(String[] args) throws IOException {
		// Runtime runtime = Runtime.getRuntime();
// new Thread(null, new Main(), "MainThreadWithLargeStack", (1024 * 1024) *1024).start();
		new Main().run();
// long usedMemory = runtime.totalMemory() - runtime.freeMemory();
// System.err.printf("使用メモリ: %.2f MB%n", usedMemory / 1024.0 / 1024.0);
		MyPrintWriter.getInstance().flush();
		MergeFiles.export();
		JavaToCpp.export();
	}

	java.util.SplittableRandom rnd = new java.util.SplittableRandom();

	public void run() {
		FastScanner sc=FastScanner.getInstance();
		MyPrintWriter pw=MyPrintWriter.getInstance();
		pw.println(rnd.nextInt(500));
	}
	
	void tr(Object... objects) {
		System.out.println(Arrays.deepToString(objects));
	}
}

