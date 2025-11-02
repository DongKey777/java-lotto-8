package lotto.domain;

public class LottoRankCount {
    private final int matchCount;
    private final boolean hasBonus;
    private final int prize;
    private final int count;

    public LottoRankCount(int matchCount, boolean hasBonus, int prize, int count) {
        this.matchCount = matchCount;
        this.hasBonus = hasBonus;
        this.prize = prize;
        this.count = count;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean hasBonus() {
        return hasBonus;
    }

    public int getPrize() {
        return prize;
    }

    public int getCount() {
        return count;
    }
}
