package it.exam.canvas.domain;

public class PremiumMembership extends Membership {
    private int personalTrainerSessions;
    private boolean spaAccess;
    private boolean nutritionPlan;

    public PremiumMembership() {
        super();
        this.personalTrainerSessions = 0;
        this.spaAccess = true;
        this.nutritionPlan = true;
    }

    public PremiumMembership(int personalTrainerSessions, boolean spaAccess, boolean nutritionPlan) {
        super();
        this.personalTrainerSessions = personalTrainerSessions;
        this.spaAccess = spaAccess;
        this.nutritionPlan = nutritionPlan;
    }

    public int getPersonalTrainerSessions() {
        return personalTrainerSessions;
    }

    public void setPersonalTrainerSessions(int personalTrainerSessions) {
        this.personalTrainerSessions = personalTrainerSessions;
    }

    public boolean isSpaAccess() {
        return spaAccess;
    }

    public void setSpaAccess(boolean spaAccess) {
        this.spaAccess = spaAccess;
    }

    public boolean isNutritionPlan() {
        return nutritionPlan;
    }

    public void setNutritionPlan(boolean nutritionPlan) {
        this.nutritionPlan = nutritionPlan;
    }

    @Override
    public String toString() {
        return super.toString() +
                " [personalTrainerSessions=" + personalTrainerSessions +
                ", spaAccess=" + spaAccess +
                ", nutritionPlan=" + nutritionPlan + "]";
    }
}

