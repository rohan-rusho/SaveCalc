package co.example.home.familycarepestcontrol;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerFileType;
    private EditText inputDurationOrSize;
    private Button btnCalcStorage, btnResetSaveCalc;
    private CardView resultCardSaveCalc;
    private TextView textSaveCalcResult;

    private static final String[] FILE_TYPES = {"Video (min)", "Audio (min)", "Image (files)", "Document (files)"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerFileType = findViewById(R.id.spinnerFileType);
        inputDurationOrSize = findViewById(R.id.inputDurationOrSize);
        btnCalcStorage = findViewById(R.id.btnCalcStorage);
        btnResetSaveCalc = findViewById(R.id.btnResetSaveCalc);
        resultCardSaveCalc = findViewById(R.id.resultCardSaveCalc);
        textSaveCalcResult = findViewById(R.id.textSaveCalcResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, FILE_TYPES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFileType.setAdapter(adapter);

        btnCalcStorage.setOnClickListener(v -> {
            String selectedType = spinnerFileType.getSelectedItem().toString();
            String inputStr = inputDurationOrSize.getText().toString().trim();

            if (TextUtils.isEmpty(inputStr)) {
                inputDurationOrSize.setError("Please enter a value");
                return;
            }

            int value;
            try {
                value = Integer.parseInt(inputStr);
            } catch (NumberFormatException e) {
                inputDurationOrSize.setError("Please enter a valid number");
                return;
            }

            String result = estimateStorage(selectedType, value);
            textSaveCalcResult.setText("Estimated storage: " + result);
            resultCardSaveCalc.setVisibility(View.VISIBLE);
        });

        btnResetSaveCalc.setOnClickListener(v -> {
            inputDurationOrSize.setText("");
            resultCardSaveCalc.setVisibility(View.GONE);
        });
    }

    // Simple estimation (customize as needed):
    // Video: 100MB/min, Audio: 1MB/min, Image: 2MB/file, Document: 0.05MB/file
    private String estimateStorage(String type, int value) {
        double storageMB = 0;
        switch (type) {
            case "Video (min)": storageMB = value * 100; break;
            case "Audio (min)": storageMB = value * 1; break;
            case "Image (files)": storageMB = value * 2; break;
            case "Document (files)": storageMB = value * 0.05; break;
        }
        if (storageMB > 1024)
            return String.format("%.2f GB", storageMB / 1024.0);
        else
            return String.format("%.0f MB", storageMB);
    }
}