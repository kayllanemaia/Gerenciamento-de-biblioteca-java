import javax.swing.JOptionPane;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Seja bem-vindo ao sistema de gerenciamento da biblioteca!");

        ArrayList<String> titulos = new ArrayList<>();
        ArrayList<String> autores = new ArrayList<>();
        ArrayList<Integer> anos = new ArrayList<>();
        ArrayList<Integer> codigos = new ArrayList<>();
        ArrayList<Boolean> emprestados = new ArrayList<>();
        ArrayList<String> leitores = new ArrayList<>();

        int numero = 0;

        while (true) {
            int opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "MENU DA BIBLIOTECA\n" +
                            "1 - Cadastrar novo livro\n" +
                            "2 - Listar todos os livros\n" +
                            "3 - Buscar livro por título\n" +
                            "4 - Realizar empréstimo de livro\n" +
                            "5 - Registrar devolução de livro\n" +
                            "6 - Excluir livro do sistema\n" +
                            "7 - Listar livros emprestados\n" +
                            "8 - Contar livros disponíveis e emprestados\n" +
                            "9 - Sair"
            ));

            if (opcao == 1) {
                String titulo = JOptionPane.showInputDialog("Digite o título do livro:");
                String autor = JOptionPane.showInputDialog("Digite o autor do livro:");
                int ano = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano de publicação:"));

                numero++;
                titulos.add(titulo);
                autores.add(autor);
                anos.add(ano);
                codigos.add(numero);
                emprestados.add(false);
                leitores.add(""); // sem leitor no cadastro

                JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso! Código: " + numero);
            }

            else if (opcao == 2) {
                if (titulos.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nenhum livro cadastrado.");
                } else {
                    StringBuilder lista = new StringBuilder("Lista de livros:\n");
                    for (int i = 0; i < titulos.size(); i++) {
                        lista.append("Código: ").append(codigos.get(i))
                                .append(" | Título: ").append(titulos.get(i))
                                .append(" | Autor: ").append(autores.get(i))
                                .append(" | Ano: ").append(anos.get(i))
                                .append(" | Status: ").append(emprestados.get(i) ? "Emprestado" : "Disponível")
                                .append(emprestados.get(i) ? " | Leitor: " + leitores.get(i) : "")
                                .append("\n");
                    }
                    JOptionPane.showMessageDialog(null, lista.toString());
                }
            }

            else if (opcao == 3) {
                String busca = JOptionPane.showInputDialog("Digite o título do livro:");
                StringBuilder resultado = new StringBuilder("Resultados da busca:\n");
                boolean encontrado = false;

                for (int i = 0; i < titulos.size(); i++) {
                    if (titulos.get(i).toLowerCase().contains(busca.toLowerCase())) {
                        resultado.append("Código: ").append(codigos.get(i))
                                .append(" | Título: ").append(titulos.get(i))
                                .append(" | Autor: ").append(autores.get(i))
                                .append(" | Ano: ").append(anos.get(i))
                                .append(" | Status: ").append(emprestados.get(i) ? "Emprestado" : "Disponível")
                                .append(emprestados.get(i) ? " | Leitor: " + leitores.get(i) : "")
                                .append("\n");
                        encontrado = true;
                    }
                }

                JOptionPane.showMessageDialog(null, encontrado ? resultado.toString() : "Nenhum livro encontrado.");
            }

            else if (opcao == 4) {
                int codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do livro para empréstimo:"));
                int index = codigos.indexOf(codigo);

                if (index == -1) {
                    JOptionPane.showMessageDialog(null, "Código não encontrado.");
                } else if (emprestados.get(index)) {
                    JOptionPane.showMessageDialog(null, "Livro já está emprestado.");
                } else {
                    String leitor = JOptionPane.showInputDialog("Digite o nome do leitor:");
                    emprestados.set(index, true);
                    leitores.set(index, leitor);
                    JOptionPane.showMessageDialog(null, "Livro emprestado com sucesso!");
                }
            }

            else if (opcao == 5) {
                int codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do livro para devolução:"));
                int index = codigos.indexOf(codigo);

                if (index == -1) {
                    JOptionPane.showMessageDialog(null, "Código não encontrado.");
                } else if (!emprestados.get(index)) {
                    JOptionPane.showMessageDialog(null, "Esse livro já estava disponível.");
                } else {
                    emprestados.set(index, false);
                    leitores.set(index, "");
                    JOptionPane.showMessageDialog(null, "Livro devolvido com sucesso!");
                }
            }

            else if (opcao == 6) {
                int codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código do livro para excluir:"));
                int index = codigos.indexOf(codigo);

                if (index == -1) {
                    JOptionPane.showMessageDialog(null, "Código não encontrado.");
                } else if (emprestados.get(index)) {
                    JOptionPane.showMessageDialog(null, "Não é possível excluir um livro emprestado.");
                } else {
                    int confirm = JOptionPane.showConfirmDialog(null,
                            "Tem certeza que deseja excluir o livro " + titulos.get(index) + "?",
                            "Confirmação", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        titulos.remove(index);
                        autores.remove(index);
                        anos.remove(index);
                        codigos.remove(index);
                        emprestados.remove(index);
                        leitores.remove(index);
                        JOptionPane.showMessageDialog(null, "Livro removido do sistema.");
                    }
                }
            }

            else if (opcao == 7) {
                StringBuilder lista = new StringBuilder("Livros emprestados:\n");
                boolean encontrado = false;

                for (int i = 0; i < titulos.size(); i++) {
                    if (emprestados.get(i)) {
                        lista.append("Código: ").append(codigos.get(i))
                                .append(" | Título: ").append(titulos.get(i))
                                .append(" | Leitor: ").append(leitores.get(i))
                                .append("\n");
                        encontrado = true;
                    }
                }

                JOptionPane.showMessageDialog(null, encontrado ? lista.toString() : "Nenhum livro emprestado no momento.");
            }

            else if (opcao == 8) {
                int disponiveis = 0, emprestadosQtd = 0;
                for (boolean e : emprestados) {
                    if (e) emprestadosQtd++;
                    else disponiveis++;
                }
                int total = titulos.size();
                JOptionPane.showMessageDialog(null,
                        "Resumo da biblioteca:\n" +
                                "Livros disponíveis: " + disponiveis + "\n" +
                                "Livros emprestados: " + emprestadosQtd + "\n" +
                                "Total de livros: " + total);
            }

            else if (opcao == 9) {
                JOptionPane.showMessageDialog(null, "Saindo da biblioteca. Obrigado por utilizar nosso sistema!");
                break;
            }

            else {
                JOptionPane.showMessageDialog(null, "Opção inválida, tente novamente.");
            }
        }
    }
}