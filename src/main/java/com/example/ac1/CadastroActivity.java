package com.example.ac1;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CadastroActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Voltar(View view)
    {
        finish();
    }

    /*confirm_button.setOnClickListener({
        String nome = edtNome.getText().toString();
        String email = edtEmail.getText().toString();
        String phone = edtPhone.getText().toString();
        String type = edtType.getText().toString();
        String city = edtCity.getText().toString();
        String favorite = edtFavorite.getText().toString();

        if (!nome.isEmpty() && !email.isEmpty() && !phone.isEmpty() && !type.isEmpty() && !city.isEmpty() && !favorite.isEmpty()) {
            long resultado = databaseHelper.inserirUsuario(nome, email);
            if (resultado != -1) {
                Toast.makeText(this, "Usuário salvo!", Toast.LENGTH_SHORT).show();
                edtNome.setText("");
                edtEmail.setText("");
                edtPhone.setText("");
                edtType.setText("");
                edtCity.setText("");
                edtFavorite.setText("");
                inserirUsuarios();
            } else {
                Toast.makeText(this, "Erro ao salvar!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
        }
    }*/

}
