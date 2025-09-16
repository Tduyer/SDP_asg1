package com.example.ms;


public class MsBuilder implements Builder {
    private CupType cupType;
    private MSType msType;
    private DecorType decorType;
    private TubeType tubeType;

    @Override
    public void setCupType(CupType type) {
        this.cupType = type;
    }

    @Override
    public void setMSType(MSType type) {
        this.msType = type;
    }

    @Override
    public void setDecorType(DecorType type) {
        this.decorType = type;
    }

    @Override
    public void setTubeType(TubeType type) {
        this.tubeType = type;
    }

    public Ms getResult() {
        return new Ms(cupType, msType, decorType, tubeType);
    }
}

