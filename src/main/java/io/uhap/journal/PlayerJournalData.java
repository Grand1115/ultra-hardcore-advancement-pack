package io.uhap.journal;

public class PlayerJournalData {

    private final AdvancementProgress progress = new AdvancementProgress();

    private SurvivorPath selectedPath;

    private SurvivorRank rank = SurvivorRank.NOVICE;

    private JournalPage currentPage = JournalPage.HOME;

    private int survivorPoints;

    private boolean claimedCelebrationReward;

    public SurvivorPath getSelectedPath() {
        return selectedPath;
    }

    public AdvancementProgress getProgress() {
        return progress;
    }

    public void setSelectedPath(SurvivorPath selectedPath) {
        this.selectedPath = selectedPath;
    }

    public boolean hasChosenPath() {
        return selectedPath != null;
    }

    public SurvivorRank getRank() {
        return rank;
    }

    public void setRank(SurvivorRank rank) {
        this.rank = rank;
    }

    public JournalPage getCurrentPage() {
        return currentPage;
    }

    public void nextPage() {

        JournalPage[] pages = JournalPage.values();

        int nextIndex = (currentPage.ordinal() + 1) % pages.length;

        currentPage = pages[nextIndex];
    }

    public void previousPage() {

        JournalPage[] pages = JournalPage.values();

        int previousIndex =
                (currentPage.ordinal() - 1 + pages.length)
                        % pages.length;

        currentPage = pages[previousIndex];
    }

    public void setCurrentPage(JournalPage currentPage) {
        this.currentPage = currentPage;
    }

    public int getSurvivorPoints() {
        return survivorPoints;
    }

    public void setSurvivorPoints(int survivorPoints) {
        this.survivorPoints = survivorPoints;
    }

    public void addSurvivorPoints(int amount) {
        survivorPoints += amount;
    }

    public void removeSurvivorPoints(int amount) {
        survivorPoints = Math.max(0, survivorPoints - amount);
    }

    public boolean hasSurvivorPoints(int amount) {
        return survivorPoints >= amount;
    }

    public boolean hasClaimedCelebrationReward() {
        return claimedCelebrationReward;
    }

    public void setClaimedCelebrationReward(
            boolean claimedCelebrationReward
    ) {
        this.claimedCelebrationReward =
                claimedCelebrationReward;
    }

    public void updateRank() {
        AdvancementRankManager rankManager = new AdvancementRankManager();

        this.rank = rankManager.calculateRank(
                progress.getAdvancementCount()
        );

    }
}