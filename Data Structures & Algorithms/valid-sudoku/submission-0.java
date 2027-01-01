class Solution {
    boolean validSub(char[][] board, int sr, int er, int sc, int ec) {
        Set<Character> st = new HashSet<>();
        for (int row = sr; row <= er; row++) {
            for (int col = sc; col <= ec; col++) {
                char ch = board[row][col];
                if (ch == '.')
                    continue;
                if (st.contains(ch))
                    return false;
                st.add(ch);
            }
        }
        return true;
    }

    boolean isValidSudoku(char[][] board) {
        // validate rows
        for (int row = 0; row < 9; row++) {
            Set<Character> st = new HashSet<>();
            for (int col = 0; col < 9; col++) {
                char ch = board[row][col];
                if (ch == '.')
                    continue;
                if (st.contains(ch))
                    return false;
                st.add(ch);
            }
        }

        // validate columns
        for (int col = 0; col < 9; col++) {
            Set<Character> st = new HashSet<>();
            for (int row = 0; row < 9; row++) {
                char ch = board[row][col];
                if (ch == '.')
                    continue;
                if (st.contains(ch))
                    return false;
                st.add(ch);
            }
        }

        // validate ech 3*3 box
        for (int sr = 0; sr < 9; sr += 3) {
            int er = sr + 2;
            for (int sc = 0; sc < 9; sc += 3) {
                int ec = sc + 2;
                if (!validSub(board, sr, er, sc, ec))
                    return false;
            }
        }

        return true;
    }
}