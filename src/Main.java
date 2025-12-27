import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte opcao;
        //Escolhe se quer trabalhar com matrizes ou vetores inicialmente
        while (true) {
            System.out.println("Sistema Interativo de Matrizes e Vetores");
            System.out.println("1. Criar uma Matriz");
            System.out.println("2. Criar um Vetor");
            System.out.println("0. Sair");
            System.out.print("Digite sua escolha: ");
            try{
                opcao = sc.nextByte();
                if (opcao > 2 || opcao < 0) {
                    throw new IllegalArgumentException("Insira uma das opções válidas");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Erro: Insira um número inteiro");
                sc.nextLine();
            }
        }
        //Cria a Matriz que quiser
        if (opcao == 1) {
            int linha;
            int coluna;
            //Recebe o número de linhas
            while (true) {
                try {
                    System.out.print("Insira o número de linhas: ");
                    linha = sc.nextInt();
                    if (linha <= 0) {
                        throw new IllegalArgumentException("Insira um número inteiro maior que zero");
                    }
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Insira um número inteiro");
                    sc.nextLine();
                }
            }
            //Recebe o número de colunas
            while (true) {
                try {
                    System.out.print("Insira o número de colunas: ");
                    coluna = sc.nextInt();
                    if (coluna <= 0) {
                        throw new IllegalArgumentException("Insira um número inteiro maior que zero");
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Insira um número inteiro");
                    sc.nextLine();
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
            //Preenche a Matriz
            double[] elemento = new double[linha * coluna];
            for (int i = 0; i < linha; i++) {
                for (int j = 0; j < coluna; j++) {
                    while (true){
                        System.out.print("Insira o elemento da linha " + (i + 1) + ", coluna " + (j + 1) +": ");
                        try {
                            elemento[i * coluna + j] = sc.nextDouble();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um número real");
                            sc.nextLine();
                        }
                    }
                }
            }
            //Mostra a matriz no console
            System.out.println("Matriz criada: ");
            Matrix m = new Matrix(linha, coluna, elemento);
            m.printMatrix();
            byte opcao11m;
            //Menu dedicado somente para a matriz
            do {
                while (true) {
                    System.out.println("====MENU MATRIZ====");
                    System.out.println("1. Visualizar a Matriz");
                    System.out.println("2. Visualizar um elemento da Matriz");
                    System.out.println("3. Modificar os elementos da Matriz");
                    System.out.println("4. Linear Algebra");
                    System.out.println("0. Encerrar o programa");
                    System.out.print("Digite sua escolha: ");
                    try {
                        opcao11m = sc.nextByte();
                        if (opcao11m < 0 || opcao11m > 4) {
                            throw new IllegalArgumentException("Insira uma das opções válidas");
                        }
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Insira um número inteiro");
                        sc.nextLine();
                    }

                }
                //Printar a matriz
                if (opcao11m == 1) {
                    m.printMatrix();
                    //Visualizar um elemento específico da matriz
                } else if (opcao11m == 2) {
                    int i;
                    int j;
                    //Escolhe a linha do elemento que quer visualizar
                    while (true) {
                        try {
                            System.out.print("Insira a linha: ");
                            i = sc.nextInt();
                            if (i > linha || i <= 0) {
                                throw new IllegalArgumentException("Insira um número inteiro maior que zero e menor ou igual ao número de linhas da matriz");
                            }
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um número inteiro");
                            sc.nextLine();
                        }
                    }
                    //Escolhe a coluna do elemento que quer visualizar
                    while (true) {
                        try {
                            System.out.print("Insira a coluna: ");
                            j = sc.nextInt();
                            if (j <= 0 || j > coluna) {
                                throw new IllegalArgumentException("Insira um número inteiro maior que zero e menor ou igual ao número de colunas da matriz");
                            }
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um número inteiro");
                            sc.nextLine();
                        }
                    }
                    System.out.println("Linha: " + i + ", Coluna: " + j);
                    System.out.println(m.get(i, j));
                    //Editar um elemento específico da matriz
                } else if (opcao11m == 3) {
                    int i;
                    int j;
                    double valor;
                    //Escolhe a linha do elemento que quer alterar
                    while (true) {
                        try {
                            System.out.print("Insira a linha do elemento que deseja alterar: ");
                            i = sc.nextInt();
                            if (i <= 0 || i > linha) {
                                throw new IllegalArgumentException("Insira um número inteiro maior que zero e menor ou igual ao número de linhas da matriz");
                            }
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um número inteiro");
                            sc.nextLine();
                        }
                    }
                    //Escolhe a coluna do elemento que quer alterar
                    while (true) {
                        try {
                            System.out.print("Insira a coluna do elemento que deseja alterar: ");
                            j = sc.nextInt();
                            if (j <= 0 || j > coluna) {
                                throw new IllegalArgumentException("Insira um número inteiro maior que zero e menor ou igual ao número de linhas da matriz");
                            }
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um número inteiro");
                            sc.nextLine();
                        }
                    }
                    //Mostra o elemento atual e recebe o novo elemento
                    while (true) {
                        System.out.println("Elemento atual da linha " + i + ", coluna " + j + ": " + m.get(i, j));
                        System.out.print("Insira o novo valor: ");
                        try {
                            valor = sc.nextDouble();
                            m.set(i, j, valor);
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um Número real");
                            sc.nextLine();
                        }
                    }
                    //Printa a nova matriz
                    System.out.println("Nova matriz: ");
                    m.printMatrix();
                    //Menu de operações de álgebra linear para matrizes
                } else if (opcao11m == 4) {
                    while (true) {
                        byte opcao11mla;
                        while (true) {
                            System.out.println("OPERAÇÕES COM MATRIZES");
                            System.out.println("1. Transposta");
                            System.out.println("2. Soma");
                            System.out.println("3. Multiplicação elemento a elemento");
                            System.out.println("4. Multiplicação entre matrizes");
                            System.out.println("5. Eliminação Gaussiana");
                            System.out.println("6. Resolver Sistema Linear (Matriz formato n x (n + 1))");
                            System.out.println("0. Voltar");
                            System.out.print("Digite sua escolha: ");
                            try {
                                opcao11mla = sc.nextByte();
                                if (opcao11mla > 6 || opcao11mla < 0) {
                                    throw new IllegalArgumentException("Insira uma das opções válidas");
                                }
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Erro: " + e.getMessage());
                            } catch (InputMismatchException e) {
                                System.out.println("Erro: Insira um número inteiro");
                                sc.nextLine();
                            }

                        }
                        //Mostra a matriz transposta
                        if (opcao11mla == 1) {
                            Matrix mt = (Matrix) LinearAlgebra.transpose(m);
                            System.out.println("Matriz Transposta: ");
                            mt.printMatrix();
                            //Inicia a soma da matriz atual com outra matriz que será construída
                        } else if (opcao11mla == 2) {
                            System.out.println("ATENÇÃO: VOCÊ DEVERÁ SOMAR UMA MATRIZ DE MESMA DIMENSÃO DA MATRIZ CRIADA ANTERIORMENTE");
                            System.out.println("(ou seja uma matriz " + linha + "x" + coluna + ")");
                            m.printMatrix();
                            //Preenche a nova matriz que irá somar com a já criada
                            double[] elementos2 = new double[linha * coluna];
                            for (int i = 0; i < linha; i++) {
                                for (int j = 0; j < coluna; j++) {
                                    while (true) {
                                        System.out.print("Insira o elemento da linha " + (i + 1) + ", coluna " + (j + 1) + ": ");
                                        try {
                                            elementos2[i * coluna + j] = sc.nextDouble();
                                            break;
                                        } catch (InputMismatchException e) {
                                            System.out.println("Erro: Insira um número real");
                                            sc.nextLine();
                                        }
                                    }
                                }
                            }
                            //Mostra a operação
                            Matrix m2 = new Matrix(linha, coluna, elementos2);
                            Matrix ms = (Matrix) LinearAlgebra.sum(m, m2);
                            m.printMatrix();
                            System.out.println("             +             ");
                            m2.printMatrix();
                            System.out.println("             =             ");
                            ms.printMatrix();//Matriz Resultado
                            //Inicia a multiplicação elemento a elemento (por escalar ou por outra matriz)
                        } else if (opcao11mla == 3) {
                            byte opcaoem;
                            while (true) {
                                try {
                                    System.out.println("Você deseja multiplicar a matriz abaixo por um escalar ou por outra matriz?");
                                    System.out.println("1. Escalar");
                                    System.out.println("2. Matriz");
                                    System.out.print("Digite sua escolha: ");
                                    opcaoem = sc.nextByte();
                                    if (opcaoem != 2 && opcaoem != 1) {
                                        throw new IllegalArgumentException("Insira uma das opções válidas");
                                    }
                                    break;
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                } catch (InputMismatchException e) {
                                    System.out.println("Erro: Insira um número inteiro");
                                    sc.nextLine();
                                }
                            }
                            //Inserir o escalar
                            if (opcaoem == 1) {
                                double es;
                                while (true) {
                                    try {
                                        System.out.print("Insira o escalar: ");
                                        es = sc.nextDouble();
                                        break;
                                    } catch (InputMismatchException e) {
                                        System.out.println("Erro: Insira um número real");
                                        sc.nextLine();
                                    }
                                }
                                //Resultado da operação
                                Matrix mm = (Matrix) LinearAlgebra.times(es, m);
                                mm.printMatrix();
                                //Criar matriz com que irá multiplicar
                            } else if (opcaoem == 2) {
                                System.out.println("ATENÇÃO: AS DIMENSÕES DA MATRIZ QUE QUER MULTIPLICAR DEVEM SER AS MESMAS DA MATRIZ CRIADA ANTERIORMENTE");
                                m.printMatrix();
                                double[] elementos2 = new double[linha * coluna];
                                for (int i = 0; i < linha; i++) {
                                    for (int j = 0; j < coluna; j++) {
                                        while (true) {
                                            try {
                                                System.out.print("Insira o elemento da linha " + (i + 1) + ", coluna " + (j + 1) + ": ");
                                                elementos2[i * coluna + j] = sc.nextDouble();
                                                break;
                                            } catch (InputMismatchException e) {
                                                System.out.println("Erro: Insira um número real");
                                                sc.nextLine();
                                            }
                                        }
                                    }
                                }
                                //Mostra a operação
                                Matrix m2 = new Matrix(linha, coluna, elementos2);
                                Matrix mm = (Matrix) LinearAlgebra.times(m, m2);
                                m.printMatrix();
                                m2.printMatrix();
                                System.out.println("             =             ");
                                mm.printMatrix(); //Resultado
                            }
                            //Inicia a multiplicação matricial
                        } else if (opcao11mla == 4) {
                            System.out.println("ATENÇÃO: O NÚMERO DE LINHAS DA MATRIZ QUE QUER MULTIPLICAR DEVE SER O MESMO NÚMERO DE COLUNAS DA MATRIZ CRIADA ANTERIORMENTE");
                            m.printMatrix();
                            System.out.print("Insira o numero de colunas da nova matriz que irá multiplicar: ");
                            int coluna2;
                            while (true) {
                                try {
                                    coluna2 = sc.nextInt();
                                    if (coluna2 < 1) {
                                        throw new IllegalArgumentException("Insira um número inteiro maior que zero");
                                    }
                                    break;
                                } catch (InputMismatchException e) {
                                    System.out.println("Erro: Insira um número inteiro");
                                    sc.nextLine();
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Erro: " + e.getMessage());
                                }
                            }
                            //Cria a nova matriz
                            System.out.println("Nova matriz " + linha + "x" + coluna2);
                            double[] elementos2 = new double[linha * coluna2];
                            for (int i = 0; i < linha; i++) {
                                for (int j = 0; j < coluna2; j++) {
                                    System.out.print("Insira o elemento da linha " + (i + 1) + ", coluna " + (j + 1) + ": ");
                                    while (true) {
                                        try {
                                            elementos2[i * coluna2 + j] = sc.nextDouble();
                                            break;
                                        } catch (InputMismatchException e) {
                                            System.out.println("Erro: Insira um número real");
                                            sc.nextLine();
                                        }
                                    }
                                }
                            }
                            //Operação
                            Matrix m2 = new Matrix(linha, coluna2, elementos2);
                            Matrix mm = (Matrix) LinearAlgebra.dot(m, m2);
                            m.printMatrix();
                            m2.printMatrix();
                            System.out.println("             =             ");
                            mm.printMatrix();
                        } else if (opcao11mla == 5) {
                            Matrix mg = (Matrix) LinearAlgebra.gauss(m);
                            System.out.println("Nova matriz:");
                            mg.printMatrix();
                        } else if (opcao11mla == 6) {
                            Matrix msl = (Matrix) LinearAlgebra.solve(m);
                            System.out.println("Sistema Linear:");
                            msl.printMatrix();
                        }
                        if (opcao11mla == 0) {
                            break;
                        }
                    }
                }

            } while (opcao11m != 0);
            //Cria o vetor que quiser
        } else if (opcao == 2) {
            int dimensao;
            while (true) {
                try {
                    System.out.print("Insira a dimensão do Vetor: ");
                    dimensao = sc.nextInt();
                    if (dimensao <= 0) {
                        throw new IllegalArgumentException("Insira um valor inteiro e positivo.");
                    }
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Insira um número inteiro");
                    sc.nextLine();
                }
            }
            double[] vetor = new double[dimensao];
            for (int i = 0; i < dimensao; i++) {
                while (true){
                    try {
                        System.out.println("Insira o valor da " + (i + 1) + "ª dimensão");
                        vetor[i] = sc.nextDouble();
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Insira um número inteiro");
                        sc.nextLine();
                    }
                }

            }
            System.out.println("Vetor criado:");

            Vector v = new Vector(dimensao, vetor);
            v.printVector();

            byte opcaov;
            do {
                while (true) {
                    System.out.println("====MENU VETOR====");
                    System.out.println("1. Visualizar o Vetor");
                    System.out.println("2. Visualizar um elemento do Vetor");
                    System.out.println("3. Modificar os elementos do Vetor");
                    System.out.println("4. Obter Dimensão do Vetor");
                    System.out.println("5. Linear Algebra");
                    System.out.println("0. Sair");
                    System.out.print("Digite sua escolha: ");
                    try {
                        opcaov = sc.nextByte();
                        if (opcaov < 0 || opcaov > 5) {
                            throw new IllegalArgumentException("Insira uma das opções válidas");
                        }
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Insira um número inteiro");
                        sc.nextLine();
                    }
                }
                if (opcaov == 1) {
                    v.printVector();
                } else if (opcaov == 2) {
                    byte i;
                    while (true) {
                        System.out.print("Insira a variável: ");
                        try {
                            i = sc.nextByte();
                            if (i > dimensao || i < 1) {
                                throw new IllegalArgumentException("Insira um número inteiro maior que zero e menor ou igual ao número de variáveis do vetor");
                            }
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("\nErro: " + e.getMessage());
                        } catch (InputMismatchException e) {
                            System.out.println("\nErro: Insira um número inteiro");
                            sc.nextLine();
                        }

                    }
                    System.out.print("A variável " + i + " é ");
                    System.out.println(v.get(i));
                } else if (opcaov == 3) {
                    byte i;
                    double valor;
                    while (true) {
                        System.out.print("Insira a variável: ");
                        try {
                            i = sc.nextByte();
                            if (i > dimensao || i < 1) {
                                throw new IllegalArgumentException("Insira um número inteiro maior que zero e menor ou igual ao número de variáveis do vetor");
                            }
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } catch (InputMismatchException e) {
                            System.out.println("Erro: Insira um número inteiro");
                            sc.nextLine();
                        }

                    }

                    System.out.print("Insira o novo valor da " + i + "ª variável: ");
                    valor = sc.nextDouble();
                    v.set(i, valor);
                    System.out.println("Novo vetor: ");
                    v.printVector();
                } else if (opcaov == 4) {
                    System.out.println("O Vetor possui " + dimensao + " dimensões.");
                } else if (opcaov == 5) {
                    byte opcaovla;
                    do {
                        while (true) {
                            v.printVector();
                            System.out.println("OPERAÇÕES COM VETORES");
                            System.out.println("1. Transposta");
                            System.out.println("2. Soma");
                            System.out.println("3. Multiplicação elemento a elemento");
                            System.out.println("4. Multiplicação entre matrizes");
                            System.out.println("0. Voltar");
                            System.out.print("Digite sua escolha: ");
                            try {
                                opcaovla = sc.nextByte();
                                if (opcaovla > 4 || opcaovla < 0) {
                                    throw new IllegalArgumentException("Insira uma das opções válidas");
                                }
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Erro: " + e.getMessage());
                            } catch (InputMismatchException e) {
                                System.out.println("Erro: Insira um número inteiro");
                                sc.nextLine();
                            }
                        }
                        if (opcaovla == 1) {
                            Vector vt = (Vector) LinearAlgebra.transpose(v);
                            System.out.println("Matriz Transposta do Vetor:");
                            vt.printVector();
                        } else if (opcaovla == 2) {
                            System.out.println("ATENÇÃO: VOCÊ DEVERÁ SOMAR UM VETOR DE MESMA DIMENSÃO DO VETOR CRIADO ANTERIORMENTE");
                            System.out.println("(ou seja um vetor de " + dimensao + " dimensões)");
                            v.printVector();
                            //Preenche o novo vetor que irá somar com o já criado
                            double[] vetor2 = new double[dimensao];
                            for (int i = 0; i < dimensao; i++) {
                                while (true) {
                                    System.out.print("Insira o elemento da " + (i + 1) + "ª dimensão: ");
                                    try {
                                        vetor2[i] = sc.nextDouble();
                                        break;
                                    } catch (InputMismatchException e) {
                                        System.out.println("Erro: Insira um número real");
                                        sc.nextLine();
                                    }
                                }
                            }
                            //Mostra a operação
                            Vector v2 = new Vector(dimensao, vetor2);
                            Vector vs = (Vector) LinearAlgebra.sum(v, v2);
                            v.printVector();
                            System.out.println("             +             ");
                            v2.printVector();
                            System.out.println("             =             ");
                            vs.printVector();//Matriz Resultado
                            //Inicia a multiplicação elemento a elemento (por escalar ou por outro vetor)
                        } else if (opcaovla == 3) {
                        byte opcaoev;
                        while (true) {
                            try {
                                System.out.println("Você deseja multiplicar o vetor acima por um escalar ou por outro vetor?");
                                System.out.println("1. Escalar");
                                System.out.println("2. Vetor");
                                System.out.print("Digite sua escolha: ");
                                opcaoev = sc.nextByte();
                                if (opcaoev != 2 && opcaoev != 1) {
                                    throw new IllegalArgumentException("Insira uma das opções válidas");
                                }
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Erro: " + e.getMessage());
                            } catch (InputMismatchException e) {
                                System.out.println("Erro: Insira um número inteiro");
                                sc.nextLine();
                            }
                        }
                        //Inserir o escalar
                        if (opcaoev == 1) {
                            double es;
                            while (true) {
                                try {
                                    System.out.print("Insira o escalar: ");
                                    es = sc.nextDouble();
                                    break;
                                } catch (InputMismatchException e) {
                                    System.out.println("Erro: Insira um número real");
                                    sc.nextLine();
                                }
                            }
                            //Resultado da operação
                            Vector vm = (Vector) LinearAlgebra.times(es, v);
                            vm.printVector();
                            //Criar matriz com que irá multiplicar
                        } else if (opcaoev == 2) {
                            System.out.println("ATENÇÃO: AS DIMENSÕES DO VETOR QUE QUER MULTIPLICAR DEVEM SER AS MESMAS DO VETOR CRIADO ANTERIORMENTE");
                            v.printVector();
                            double[] vetor2 = new double[dimensao];
                            for (int i = 0; i < dimensao; i++) {
                                while (true) {
                                    try {
                                        System.out.print("Insira o elemento da " + (i + 1) + "ª dimensão: ");
                                        vetor2[i] = sc.nextDouble();
                                        break;
                                    } catch (InputMismatchException e) {
                                        System.out.println("Erro: Insira um número real");
                                        sc.nextLine();
                                    }
                                }
                            }
                            //Mostra a operação
                            Vector v2 = new Vector(dimensao, vetor2);
                            Vector vm = (Vector) LinearAlgebra.times(v, v2);
                            v.printVector();
                            v2.printVector();
                            System.out.println("             =             ");
                            vm.printVector(); //Resultado
                        }
                    }
                    } while (opcaovla != 0);
                } else if (opcaov == 0) {
                    break;
                }
            } while (opcaov != 0);
        } if (opcao == 0){
            System.out.println("Encerrando...");
            System.exit(0);
        }

    }
}

