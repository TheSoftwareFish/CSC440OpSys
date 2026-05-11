import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int iterations = 10000;
        int numProcesses = 5;
        int numResources = 3;
        Random rand = new Random();
        
        System.out.println("--- Randomized Deadlock Simulation ---");
        System.out.println("Generating data for " + iterations + " iterations...\n");

        // --- 1. RANDOMIZED BANKER'S ALGORITHM ---
        int safeCount = 0;
        long bankerTotalTime = 0;

        for (int i = 0; i < iterations; i++) {
            // Generate Random Matrices
            int[][] max = new int[numProcesses][numResources];
            int[][] alloc = new int[numProcesses][numResources];
            int[] avail = {rand.nextInt(5) + 2, rand.nextInt(5) + 2, rand.nextInt(5) + 2};

            for (int p = 0; p < numProcesses; p++) {
                for (int r = 0; r < numResources; r++) {
                    max[p][r] = rand.nextInt(10) + 1;
                    alloc[p][r] = rand.nextInt(max[p][r]); // Ensure alloc <= max
                }
            }

            long start = System.nanoTime();
            BankersAlgorithm ba = new BankersAlgorithm(numProcesses, numResources, max, alloc, avail);
            if (ba.isSafe()) safeCount++;
            bankerTotalTime += (System.nanoTime() - start);
        }

        // --- 2. RANDOMIZED WAIT-FOR GRAPH ---
        int deadlockCount = 0;
        long wfgTotalTime = 0;

        for (int i = 0; i < iterations; i++) {
            WaitForGraph wfg = new WaitForGraph(numProcesses);
            
            // Randomly create between 2 and 5 edges (dependencies)
            int edges = rand.nextInt(4) + 2; 
            for (int e = 0; e < edges; e++) {
                int u = rand.nextInt(numProcesses);
                int v = rand.nextInt(numProcesses);
                if (u != v) wfg.addEdge(u, v);
            }

            long start = System.nanoTime();
            if (wfg.detectDeadlock()) deadlockCount++;
            wfgTotalTime += (System.nanoTime() - start);
        }

        // --- FINAL DATA OUTPUT ---
        displayResults("Banker's (Prevention)", bankerTotalTime, safeCount, iterations);
        displayResults("Wait-For Graph (Detection)", wfgTotalTime, deadlockCount, iterations);
    }

    private static void displayResults(String name, long totalTime, int count, int iterations) {
        double avgTime = (double) totalTime / iterations;
        double percentage = ((double) count / iterations) * 100;

        System.out.println("Results for " + name + ":");
        System.out.printf(" > Average Overhead: %.2f ns\n", avgTime);
        System.out.printf(" > Success/Occurrence Rate: %.2f%%\n\n", percentage);
    }
}