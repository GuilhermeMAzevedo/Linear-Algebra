public class LinearAlgebra {
    public static Object transpose(Object a) {
        if (a instanceof Matrix) {
            Matrix mat = (Matrix) a;
            int r = mat.getRows();;
            int c = mat.getCols();;
            double[] elementsTranspose = new double[r*c];
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    elementsTranspose[j * r + i] = mat.get(i + 1, j + 1);
                }
            }
            return new Matrix(r, c, elementsTranspose);
        } else if (a instanceof Vector) {
            Vector vet = (Vector) a;
            return new Matrix(1, vet.getDim(), vet.getElements());
        } else {
            throw new IllegalArgumentException("O parâmetro deve ser uma Matriz ou um Vetor");
        }
    }

    public static Object sum(Object a, Object b){
        if (a instanceof Matrix && b instanceof Matrix){
            Matrix matA = (Matrix) a;
            Matrix matB = (Matrix) b;
            double[] elementsSum;
            if (matA.getRows() != matB.getRows() || matA.getCols() != matB.getCols()) {
                throw new IllegalArgumentException("As matrizes devem possuir as mesmas dimensões");
            } else {
                elementsSum = new double[matA.getCols() * matA.getRows()];
                for (int i = 0; i < matA.getRows(); i++) {
                    for (int j = 0; j < matA.getCols(); j++) {
                        elementsSum[i * matA.getCols() + j] = matA.get(i + 1, j + 1) + matB.get(i + 1, j + 1);
                    }
                }
            }
            return new Matrix(matA.getRows(), matA.getCols(), elementsSum);
        } else if (a instanceof Vector && b instanceof Vector) {
            Vector vetA = (Vector) a;
            Vector vetB = (Vector) b;
            double[] elementsSum;
            if (vetA.getDim() != vetB.getDim()){
                throw new IllegalArgumentException("Os vetores devem possuir as mesmas dimensões");
            } else {
                elementsSum = new double[vetA.getDim()];
                for (int i = 0; i < vetA.getDim(); i++) {
                    elementsSum[i] = vetA.get(i + 1) + vetB.get(i + 1);
                }
            }
            return new Vector(vetA.getDim(), elementsSum);
        } else {
            throw new IllegalArgumentException("Parâmetros devem ser ambos Matrizes ou ambos Vetores");
        }
    }

    public static Object times(Object a, Object b){
        if (a instanceof Double && b instanceof Matrix) {
            double escalar = (Double) a;
            Matrix mat = (Matrix) b;
            double[] elementsTimes = new double[mat.getCols() * mat.getRows()];
            for (int i = 0; i < mat.getRows(); i++) {
                for (int j = 0; j < mat.getCols(); j++) {
                    elementsTimes[i * mat.getCols() + j] =  escalar * mat.get(i + 1,j + 1);
                }
            }
            return new Matrix(mat.getRows(), mat.getCols(), elementsTimes);
        } else if (b instanceof Double && a instanceof Matrix) {
            double escalar = (Double) b;
            Matrix mat = (Matrix) a;
            double[] elementsTimes = new double[mat.getCols() * mat.getRows()];
            for (int i = 0; i < mat.getRows(); i++) {
                for (int j = 0; j < mat.getCols(); j++) {
                    elementsTimes[i * mat.getCols() + j] =  escalar * mat.get(i + 1,j + 1);
                }
            }
            return new Matrix(mat.getRows(), mat.getCols(), elementsTimes);
        } else if (a instanceof Double && b instanceof Vector) {
            double escalar = (Double) a;
            Vector vet = (Vector) b;
            double[] elementsTimes = new double[vet.getDim()];
            for (int i = 0; i < vet.getDim(); i++) {
                elementsTimes[i] = escalar * vet.get(i + 1);
            }
            return new Vector(vet.getDim(), elementsTimes);
        } else if (b instanceof Double && a instanceof Vector) {
            double escalar = (Double) b;
            Vector vet = (Vector) a;
            double[] elementsTimes = new double[vet.getDim()];
            for (int i = 0; i < vet.getDim(); i++) {
                elementsTimes[i] = escalar * vet.get(i + 1);
            }
            return new Vector(vet.getDim(), elementsTimes);
        } else if (a instanceof Vector && b instanceof Vector) {
            Vector vetA = (Vector) a;
            Vector vetB = (Vector) b;
            if (vetA.getDim() != vetB.getDim()) {
                throw new IllegalArgumentException("Os vetores devem possuir as mesmas dimensões");
            } else {
                double[] elementsTimes = new double[vetA.getDim()];
                for (int i = 0; i < vetA.getDim(); i++) {
                    elementsTimes[i] = vetA.get(i + 1) * vetB.get(i + 1);
                }
                return new Vector(vetA.getDim(), elementsTimes);
            }
        } else if (a instanceof Matrix && b instanceof Matrix) {
            Matrix matA = (Matrix) a;
            Matrix matB = (Matrix) b;
            if (matA.getRows() != matB.getRows() || matA.getCols() != matB.getCols()){
                throw new IllegalArgumentException("As matrizes devem possuir as mesmas dimensões");
            } else {
                double[] elementsTimes = new double[matA.getRows() * matA.getCols()];
                for (int i = 0; i < matA.getRows(); i++) {
                    for (int j = 0; j < matA.getCols(); j++) {
                        elementsTimes[i * matA.getCols() + j] = matA.get(i + 1, j + 1) * matB.get(i + 1, j + 1);
                    }
                }
                return new Matrix(matA.getRows(), matA.getCols(), elementsTimes);
            }
        } else {
            throw new IllegalArgumentException("Parâmetros não aceitos");
        }
    }
    public static Matrix dot(Object a, Object b){
        if (a instanceof Matrix && b instanceof Matrix) {
            if (((Matrix) a).getCols() == ((Matrix) b).getRows()){
                double[] elementsDot = new double[((Matrix) a).getRows() * ((Matrix) b).getCols()];
                for (int i = 0; i < ((Matrix) a).getRows(); i++) {
                    for (int j = 0; j < ((Matrix) b).getCols(); j++) {
                        double soma = 0;
                        for (int k = 0; k < ((Matrix) a).getCols(); k++) {
                            soma = soma + ((Matrix) a).get(i + 1, k + 1) * ((Matrix) b).get(k + 1, j + 1);
                        }
                        elementsDot[i * ((Matrix) b).getCols() + j] = soma;
                    }

                }
                return new Matrix(((Matrix) a).getRows(), ((Matrix) b).getCols(), elementsDot);
            } else {
                throw new IllegalArgumentException("A quantidade de colunas da primeira matriz deve ser a mesma quantidade de linhas da segunda matriz.");
            }
        } else if (a instanceof Vector && b instanceof Matrix) {
            if (((Vector) a).getDim() == ((Matrix) b).getRows()) {
                throw new IllegalArgumentException("A quantidade de dimensões do vetor deve ser a mesma quantidade de linhas da matriz.");
            } else {
                double[] elementsDot = new double[((Matrix) b).getCols()];
                for (int i = 0; i < ((Matrix) b).getCols(); i++) {
                    double soma = 0;
                    for (int j = 0; j < ((Vector) a).getDim(); j++) {
                        soma = soma + ((Vector) a).get(j + 1) * ((Matrix) b).get(j + 1, i + 1);
                    }
                    elementsDot[i] = soma;
                }
                return new Matrix(1, ((Matrix) b).getCols(), elementsDot);
            }
        } else {
            throw new IllegalArgumentException("Tipos incompatíveis para operação dot.");
        }
    }
    public static Matrix gauss(Matrix a){
        return gauss(a, true);
    }

    public static Matrix gauss(Matrix a, boolean applyRound){
        int linhaPivo = 0;
        int colunaPivo = 0;
        double novoValor;
        while (linhaPivo < a.getRows() && colunaPivo < a.getCols()){
           int maxLinha = linhaPivo;
           double maxValor = Math.abs(a.get(linhaPivo + 1, colunaPivo + 1));
            for (int i = linhaPivo + 1; i < a.getRows(); i++) {
                if(Math.abs(a.get(i + 1, colunaPivo + 1)) > maxValor) {
                    maxValor = Math.abs(a.get(i + 1, colunaPivo + 1));
                    maxLinha = i;
                }
            }
            if (Math.abs(a.get(maxLinha + 1, colunaPivo + 1)) < 1e-10) {
                colunaPivo++;
                continue;
            }
            if (maxLinha != linhaPivo) {
                for (int i = 0; i < a.getCols(); i++) {
                    double temp = a.get(maxLinha + 1, i + 1);
                    a.set(maxLinha + 1, i + 1, a.get(linhaPivo + 1, i + 1));
                    a.set(linhaPivo + 1, i + 1, temp);
                }
            }
            for (int i = linhaPivo + 1; i < a.getRows(); i++){
                double fator = ((a.get(i + 1, colunaPivo + 1)) / (a.get(linhaPivo + 1, colunaPivo + 1)));
                for (int j = colunaPivo; j < a.getCols(); j++){
                    if (applyRound) {
                        novoValor = Math.round(a.get(i + 1, j + 1) - fator * a.get(linhaPivo + 1, j + 1) * 1e10) / 1e10;
                        if (Math.abs(novoValor) < 1e-10){
                            novoValor = 0.0;
                        }
                    } else {
                        novoValor = (a.get(i + 1, j + 1) - fator * a.get(linhaPivo + 1, j + 1));
                        if (Math.abs(novoValor) < 1e-10){
                            novoValor = 0.0;
                        }
                    }

                    a.set(i + 1, j + 1, novoValor);
                }
            }
            linhaPivo++;
            colunaPivo++;
        }
        return a;
    }
    public static Matrix solve(Matrix am){
        Matrix esc = gauss(am, false);
        double[] solucao = new double[esc.getRows()];
        if (esc.getCols() != (esc.getRows() + 1)) {
            throw new IllegalArgumentException("A matriz aumentada deve ser uma matriz quadrada com uma coluna a mais: n x (n+1)");
        } else {
            for (int i = (esc.getRows() - 1); i >= 0; i--) {
                int colunaPivo = -1;
                for (int j = 0; j < (esc.getCols() - 1); j++) {
                    if (Math.abs(esc.get(i + 1, j + 1)) > 0) {
                        colunaPivo = j + 1;
                        break;
                    }
                }

                if (colunaPivo == -1) {
                    if (esc.get(i + 1, esc.getCols()) != 0) {
                        throw new IllegalArgumentException("Sistema impossível!");
                    } else {
                        throw new IllegalArgumentException("Sistema com infinitas soluções!");
                    }
                }
                double soma = 0;
                for (int j = colunaPivo + 1; j <= (esc.getCols() - 1); j++) {
                    soma += esc.get(i + 1, j) * solucao[j - 1];
                }
                solucao[colunaPivo - 1] = (esc.get(i + 1, esc.getCols()) - soma) / esc.get(i + 1, colunaPivo);

            }
            for (int k = 0; k < solucao.length; k++) {
                double rounded = Math.round(solucao[k]);
                if (Math.abs(solucao[k] - rounded) < 1e-10) {
                    solucao[k] = rounded;
                }
            }
            return new Matrix(esc.getRows(), 1, solucao);
        }
    }
//    public static Matrix round(Matrix a){
//        for (int i = 0; i < a.getRows(); i++) {
//            for (int j = 0; j < a.getCols(); j++) {
//                a.set(i + 1, j + 1, Math.round((a.get(i + 1, j + 1) * 1e10))/1e10);
//            }
//        }
//        return a;
//    }
}
