package com.example.ms;

public class Ms {
    private final CupType cupType;
    private final MSType msType;
    private final DecorType decorType;
    private final TubeType tubeType;
    private double paper = 0;

    public Ms(CupType cupType, MSType msType, DecorType decorType, TubeType tubeType) {
        this.cupType = cupType;
        this.msType = msType;
        this.decorType = decorType;
        this.tubeType = tubeType;
    }

    public CupType getCupType() {
        return cupType;
    }

    public MSType getMSType() {
        return msType;
    }

    public DecorType getDecorType() {
        return decorType;
    }

    public TubeType getTubeType() {
        return tubeType;
    }

    @Override
    public String toString() {
        return "Ms{" +
                "cupType=" + cupType +
                ", msType=" + msType +
                ", decorType=" + decorType +
                ", tubeType=" + tubeType +
                '}';
    }
}


