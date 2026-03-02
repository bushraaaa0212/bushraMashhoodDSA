import java.io.*;
import java.util.*;

public class forked {

    public static List<int[]> generateKnightMoves(int a, int b) {
        List<int[]> moves = new ArrayList<>();
        // All 8 possible knight moves
        moves.add(new int[]{a, b});
        moves.add(new int[]{a, -b});
        moves.add(new int[]{-a, b});
        moves.add(new int[]{-a, -b});
        moves.add(new int[]{b, a});
        moves.add(new int[]{b, -a});
        moves.add(new int[]{-b, a});
        moves.add(new int[]{-b, -a});
        return moves;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int t = Integer.parseInt(br.readLine());
        while (t > 0) {
            String[] ab = br.readLine().split(" ");
            String[] xkyk = br.readLine().split(" ");
            String[] xqyq = br.readLine().split(" ");
            int a = Integer.parseInt(ab[0]);
            int b = Integer.parseInt(ab[1]);
            int xk = Integer.parseInt(xkyk[0]);
            int yk = Integer.parseInt(xkyk[1]);
            int xq = Integer.parseInt(xqyq[0]);
            int yq = Integer.parseInt(xqyq[1]);

            Set<String> kingDestinations = new HashSet<>();
            Set<String> queenDestinations = new HashSet<>();
            List<int[]> moves = generateKnightMoves(a, b);

            // Populate the king's possible destination set
            for (int[] move : moves) {
                kingDestinations.add((xk + move[0]) + "," + (yk + move[1]));
            }

            // Populate the queen's possible destination set
            for (int[] move : moves) {
                queenDestinations.add((xq + move[0]) + "," + (yq + move[1]));
            }

            // Find the intersection of the two sets
            kingDestinations.retainAll(queenDestinations);

            bw.write(kingDestinations.size() + "\n");
            t--;
        }
        bw.flush();
    }
}
