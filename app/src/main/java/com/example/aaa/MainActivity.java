package com.example.aaa;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    TextView goso;
    TextView dapso;
    Button button_ac;
    Button button_ce;
    Button button_ptram;
    Button button_chia;
    Button button_7;
    Button button_8;
    Button button_9;
    Button button_nhan;
    Button button_4;
    Button button_5;
    Button button_6;
    Button button_tru;
    Button button_1;
    Button button_2;
    Button button_3;
    Button button_cong;
    Button button_0;
    Button button_cham;
    Button button_bang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        goso = findViewById(R.id.goso);
        dapso = findViewById(R.id.dapso);
        button_0 = findViewById(R.id.button_0);
        button_1 = findViewById(R.id.button_1);
        button_2 = findViewById(R.id.button_2);
        button_3 = findViewById(R.id.button_3);
        button_4 = findViewById(R.id.button_4);
        button_5 = findViewById(R.id.button_5);
        button_6 = findViewById(R.id.button_6);
        button_7 = findViewById(R.id.button_7);
        button_8 = findViewById(R.id.button_8);
        button_9 = findViewById(R.id.button_9);
        button_ac = findViewById(R.id.button_ac);
        button_bang = findViewById(R.id.button_bang);
        button_ce = findViewById(R.id.button_ce);
        button_cham = findViewById(R.id.button_cham);
        button_chia = findViewById(R.id.button_chia);
        button_cong = findViewById(R.id.button_cong);
        button_nhan = findViewById(R.id.button_nhan);
        button_ptram = findViewById(R.id.button_ptram);
        button_tru = findViewById(R.id.button_tru);

        View.OnClickListener opgoiso = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                String sodung = goso.getText().toString();
                if (b.getText().equals(".") && sodung.endsWith(".")) {
                    return;
                }
                goso.append(b.getText());
            }
        };

        button_0.setOnClickListener(opgoiso);
        button_1.setOnClickListener(opgoiso);
        button_2.setOnClickListener(opgoiso);
        button_3.setOnClickListener(opgoiso);
        button_4.setOnClickListener(opgoiso);
        button_5.setOnClickListener(opgoiso);
        button_6.setOnClickListener(opgoiso);
        button_7.setOnClickListener(opgoiso);
        button_8.setOnClickListener(opgoiso);
        button_9.setOnClickListener(opgoiso);
        button_cham.setOnClickListener(opgoiso);


        View.OnClickListener oppheptoan = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                goso.append(b.getText());
            }
        };

        button_cong.setOnClickListener(oppheptoan);
        button_tru.setOnClickListener(oppheptoan);
        button_nhan.setOnClickListener(oppheptoan);
        button_chia.setOnClickListener(oppheptoan);

        button_ptram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goso.append("%");
            }
        });

        button_ac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goso.setText("");
                dapso.setText("0");
            }
        });

        button_ce.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = goso.getText().toString();
                if (!text.isEmpty()) {
                    goso.setText(text.substring(0, text.length() - 1));
                }
            }
        });

        button_bang.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 String layText = goso.getText().toString();

                 if (layText.isEmpty()) {
                     dapso.setText("0");
                     return;
                 }

                 try {
                     String chuanhoa = layText.replace("x", "*");
                     chuanhoa = chuanhoa.replace("X", "*");
                     chuanhoa = chuanhoa.replace("%", "/100");
                     chuanhoa = chuanhoa.replaceAll("\\s+", "");
                     Expression expression = new ExpressionBuilder(chuanhoa).build();
                     double result = expression.evaluate();
                     if (result == (long) result) {
                         dapso.setText(String.valueOf((long) result));
                     } else {
                         dapso.setText(String.valueOf(result));
                     }

                 } catch (Exception e) {
                     dapso.setText("Error");
                 }
             }
         });
    }
}