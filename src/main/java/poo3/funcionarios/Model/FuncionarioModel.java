package poo3.funcionarios.Model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class FuncionarioModel {
    private String matricula, nome, cpf, cargo;
    private LocalDate dataNascimento, dataContratacao;
    private BigDecimal salario;
    private EnderecoModel endereco;

    public FuncionarioModel(String matricula, String nome, String cpf, LocalDate dataNascimento,
                            String cargo, BigDecimal salario, LocalDate dataContratacao, EnderecoModel endereco) {
        this.matricula = matricula;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cargo = cargo;
        this.salario = salario;
        this.dataContratacao = dataContratacao;
        this.endereco = endereco;
    }

    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getCargo() { return cargo; }
    public BigDecimal getSalario() { return salario; }
    public LocalDate getDataContratacao() { return dataContratacao; }
    public EnderecoModel getEndereco() { return endereco; }

    public String toCSV() {
        return String.join(";", matricula, nome, cpf, dataNascimento.toString(), cargo,
                salario.toString(), dataContratacao.toString(),
                endereco.getLogradouro(), endereco.getNumero(), endereco.getComplemento(),
                endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep());
    }

    /**
     * MÉTODO ALTERADO PARA INCLUIR ESTADO E SALÁRIO FORMATADO
     */
    @Override
    public String toString() {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        String salarioFormatado = currencyFormat.format(salario);

        return String.format("%s (%s) - %s/%s - %s",
                nome,
                cargo,
                endereco.getCidade(),
                endereco.getEstado(),
                salarioFormatado
        );
    }
}