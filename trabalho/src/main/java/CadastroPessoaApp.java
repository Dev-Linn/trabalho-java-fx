import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class CadastroPessoaApp extends Application {

    // Armazenamento em memória
    private final List<Pessoa> listaPessoas = new ArrayList<>();

    // Componentes da interface
    private TextField tfNome, tfCpf, tfEmail, tfTelefone;
    private TableView<Pessoa> tableView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Trabalho 2 — Cadastro de Pessoas");

        // 1. Campos de texto
        tfNome = new TextField();
        tfCpf = new TextField();
        tfEmail = new TextField();
        tfTelefone = new TextField();

        // 2. Botões
        Button btnSalvar = new Button("Salvar");
        Button btnCancelar = new Button("Cancelar");
        Button btnListar = new Button("Listar");

        // 3. TableView para exibição
        tableView = new TableView<>();
        TableColumn<Pessoa, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        
        TableColumn<Pessoa, String> colCpf = new TableColumn<>("CPF");
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        
        TableColumn<Pessoa, String> colEmail = new TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        
        TableColumn<Pessoa, String> colTelefone = new TableColumn<>("Telefone");
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        
        tableView.getColumns().addAll(colNome, colCpf, colEmail, colTelefone);
        tableView.setPrefHeight(180);

        // 4. Layout
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(10));
        formGrid.setHgap(10);
        formGrid.setVgap(8);
        formGrid.add(new Label("Nome:"), 0, 0);
        formGrid.add(tfNome, 1, 0);
        formGrid.add(new Label("CPF:"), 0, 1);
        formGrid.add(tfCpf, 1, 1);
        formGrid.add(new Label("E-mail:"), 0, 2);
        formGrid.add(tfEmail, 1, 2);
        formGrid.add(new Label("Telefone:"), 0, 3);
        formGrid.add(tfTelefone, 1, 3);

        VBox btnBox = new VBox(10, btnSalvar, btnCancelar, btnListar);
        VBox root = new VBox(15, formGrid, btnBox, tableView);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 480, 480);
        primaryStage.setScene(scene);
        primaryStage.show();

        // 5. Captura de eventos
        btnSalvar.setOnAction(e -> salvarPessoa());
        btnCancelar.setOnAction(e -> limparCampos());
        btnListar.setOnAction(e -> listarPessoas());
    }

    /** Salva os dados capturados com getText() */
    private void salvarPessoa() {
        String nome = tfNome.getText().trim();
        String cpf = tfCpf.getText().trim();
        String email = tfEmail.getText().trim();
        String telefone = tfTelefone.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty()) {
            showAlert("Atenção", "Nome e CPF são obrigatórios.");
            return;
        }

        Pessoa p = new Pessoa(nome, cpf, email, telefone);
        listaPessoas.add(p);           // Armazena em memória
        tableView.getItems().add(p);   // Atualiza a TableView
        System.out.println("✅ Salvo com sucesso: " + p);
        limparCampos();
    }

    /** Limpa todos os campos de texto */
    private void limparCampos() {
        tfNome.clear();
        tfCpf.clear();
        tfEmail.clear();
        tfTelefone.clear();
    }

    /** Lista todos os registros no console */
    private void listarPessoas() {
        System.out.println("\n📋 LISTA DE PESSOAS CADASTRADAS:");
        if (listaPessoas.isEmpty()) {
            System.out.println("   (Nenhum registro encontrado)");
        } else {
            for (int i = 0; i < listaPessoas.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, listaPessoas.get(i));
            }
        }
        System.out.println("------------------------------\n");
    }

    private void showAlert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    /** Classe modelo (Pessoa) */
    public static class Pessoa {
        private String nome, cpf, email, telefone;

        public Pessoa(String nome, String cpf, String email, String telefone) {
            this.nome = nome;
            this.cpf = cpf;
            this.email = email;
            this.telefone = telefone;
        }

        // Getters necessários para o PropertyValueFactory da TableView
        public String getNome() { return nome; }
        public String getCpf() { return cpf; }
        public String getEmail() { return email; }
        public String getTelefone() { return telefone; }

        @Override
        public String toString() {
            return String.format("Nome: %-20s | CPF: %-14s | E-mail: %-25s | Tel: %s",
                    nome, cpf, email, telefone);
        }
    }
}