package ro.randomichael.audioextract.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import ro.randomichael.audioextract.R;

public class MainActivity extends AppCompatActivity {

    // ---- Screen elements ----
    private TextView textFileInfo;
    private TextView textStatus;

    private Button buttonPick;
    private Button buttonConvert;
    private Button buttonCancel;
    private Button buttonSave;

    private LinearProgressIndicator progressBar;

    private MainViewModel viewModel;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bindViews();
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        observeViewModel();
    }



    private void bindViews(){
        textFileInfo = findViewById(R.id.textFileInfo);
        textStatus = findViewById(R.id.textStatus);

        buttonPick = findViewById(R.id.buttonPick);
        buttonConvert = findViewById(R.id.buttonConvert);
        buttonCancel = findViewById(R.id.buttonCancel);
        buttonSave = findViewById(R.id.buttonSave);

        progressBar = findViewById(R.id.progress);
    }

    private void observeViewModel(){
        viewModel.getState().observe(this, state -> render(state));
    }

    private void render(UiState state){

        if(state.equals(UiState.CONVERTING)) {
            buttonPick.setEnabled(false);
            progressBar.setVisibility(View.VISIBLE);
            buttonCancel.setVisibility(View.VISIBLE);
        }else{
            buttonPick.setEnabled(true);
            progressBar.setVisibility(View.GONE);
            buttonCancel.setVisibility(View.GONE);
        }

        if(state.equals(UiState.VIDEO_SELECTED) || state.equals(UiState.DONE))
            buttonConvert.setEnabled(true);
        else
            buttonConvert.setEnabled(false);

        if(state.equals(UiState.DONE))
            buttonSave.setVisibility(View.VISIBLE);
        else
            buttonSave.setVisibility(View.GONE);
    }
}