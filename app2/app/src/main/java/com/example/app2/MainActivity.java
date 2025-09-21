package com.example.app2;


import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Referências dos campos
        TextInputLayout layoutNome = findViewById(R.id.layout_nome);
        TextInputLayout layoutEmail = findViewById(R.id.layout_email);
        TextInputLayout layoutSenha = findViewById(R.id.layout_senha);
        TextInputLayout layoutConfirmaSenha = findViewById(R.id.layout_confirma_senha);
        TextInputLayout layoutData = findViewById(R.id.layout_data);

        TextInputEditText nome = findViewById(R.id.nome_id);
        TextInputEditText email = findViewById(R.id.email_id);
        TextInputEditText senha = findViewById(R.id.senha_id);
        TextInputEditText confirmaSenha = findViewById(R.id.confirma_senha_id);
        TextInputEditText data = findViewById(R.id.data_id);
        CheckBox manterConectado = findViewById(R.id.check_manter);
        Button btnCadastrar = findViewById(R.id.btn_cadastrar);

        btnCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean valido = true;

                // Limpa erros anteriores
                layoutNome.setError(null);
                layoutEmail.setError(null);
                layoutSenha.setError(null);
                layoutConfirmaSenha.setError(null);
                layoutData.setError(null);

                // Validação do nome
                if (TextUtils.isEmpty(nome.getText())) {
                    layoutNome.setError("Informe o nome");
                    valido = false;
                }

                // Validação do e-mail
                String emailStr = email.getText() != null ? email.getText().toString() : "";
                if (TextUtils.isEmpty(emailStr) || !Patterns.EMAIL_ADDRESS.matcher(emailStr).matches()) {
                    layoutEmail.setError("E-mail inválido");
                    valido = false;
                }

                // Validação da senha
                String senhaStr = senha.getText() != null ? senha.getText().toString() : "";
                if (TextUtils.isEmpty(senhaStr) || senhaStr.length() < 6) {
                    layoutSenha.setError("Senha deve ter ao menos 6 caracteres");
                    valido = false;
                }

                // Validação de confirmação de senha
                String confirmaSenhaStr = confirmaSenha.getText() != null ? confirmaSenha.getText().toString() : "";
                if (!senhaStr.equals(confirmaSenhaStr)) {
                    layoutConfirmaSenha.setError("As senhas não coincidem");
                    valido = false;
                }

                // Validação da data de nascimento (simples, apenas não vazia)
                if (TextUtils.isEmpty(data.getText())) {
                    layoutData.setError("Informe a data de nascimento");
                    valido = false;
                }

                if (valido) {
                    Toast.makeText(MainActivity.this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}