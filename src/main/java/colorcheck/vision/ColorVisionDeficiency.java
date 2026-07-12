package colorcheck.vision;

// Transformationsmatrizen nach Machado, Oliveira & Fernandes (2009), Schweregrad 1.0.
public enum ColorVisionDeficiency {

    PROTANOPIA("Protanopie (Rotblindheit)", new double[][]{
            {0.152286, 1.052583, -0.204868},
            {0.114503, 0.786281, 0.099216},
            {-0.003882, -0.048116, 1.051998}
    }),
    DEUTERANOPIA("Deuteranopie (Grünblindheit)", new double[][]{
            {0.367322, 0.860646, -0.227968},
            {0.280085, 0.672501, 0.047413},
            {-0.011820, 0.042940, 0.968881}
    }),
    TRITANOPIA("Tritanopie (Blaublindheit)", new double[][]{
            {1.255528, -0.076749, -0.178779},
            {-0.078411, 0.930809, 0.147602},
            {0.004733, 0.691367, 0.303900}
    });

    private final String label;
    private final double[][] matrix;

    ColorVisionDeficiency(String label, double[][] matrix) {
        this.label = label;
        this.matrix = matrix;
    }

    public String label() {
        return label;
    }

    public double[][] matrix() {
        return matrix;
    }
}
