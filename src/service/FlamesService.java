package service;

public class FlamesService {

    public String computeFlames(String name1, String name2) {
        char[] a = name1.toLowerCase().replaceAll("\\s+", "").toCharArray();
        char[] b = name2.toLowerCase().replaceAll("\\s+", "").toCharArray();

        boolean[] usedA = new boolean[a.length];
        boolean[] usedB = new boolean[b.length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (!usedA[i] && !usedB[j] && a[i] == b[j]) {
                    usedA[i] = true;
                    usedB[j] = true;
                    break;
                }
            }
        }

        int count = 0;
        for (boolean u : usedA) if (!u) count++;
        for (boolean u : usedB) if (!u) count++;

        if (count == 0) return "Love";

        boolean[] removed = new boolean[6];
        int remaining = 6, idx = 0;

        while (remaining > 1) {
            int steps = count;
            while (steps > 0) {
                if (!removed[idx]) steps--;
                if (steps > 0) idx = (idx + 1) % 6;
            }
            removed[idx] = true;
            remaining--;
            idx = (idx + 1) % 6;
            while (removed[idx]) idx = (idx + 1) % 6;
        }

        if      (!removed[0]) return "Friends";
        else if (!removed[1]) return "Love";
        else if (!removed[2]) return "Affection";
        else if (!removed[3]) return "Marriage";
        else if (!removed[4]) return "Enemy";
        else                  return "Siblings";
    }

    public int getPercentage(String result) {
        if      (result.equals("Marriage"))  return 95;
        else if (result.equals("Love"))      return 85;
        else if (result.equals("Affection")) return 70;
        else if (result.equals("Friends"))   return 55;
        else if (result.equals("Siblings"))  return 40;
        else                                 return 10;
    }

    public String getMessage(String result) {
        if      (result.equals("Marriage"))  return "PERFECT MATCH !";
        else if (result.equals("Love"))      return "TRUE LOVE !";
        else if (result.equals("Affection")) return "GOOD MATCH !";
        else if (result.equals("Friends"))   return "GREAT FRIENDS !";
        else if (result.equals("Siblings"))  return "JUST LIKE SIBLINGS !";
        else                                 return "BETTER BE FRIENDS.";
    }
}
