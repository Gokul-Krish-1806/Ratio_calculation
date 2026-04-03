package PE_Calculation;


interface PE {
    double stock_currentprice(double stock);
    double eps(double eps);
}


class PE1 implements PE {

    public double stock_currentprice(double b) {
        return b;
    }

    public double eps(double eps) {
        return eps;
    }

    public double calculatePE(double stock, double eps) {
        if (eps == 0) {
            System.out.println("EPS cannot be zero");
            return 0;
        }
        return stock / eps;
    }
}
