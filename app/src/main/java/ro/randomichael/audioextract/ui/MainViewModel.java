package ro.randomichael.audioextract.ui;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class MainViewModel extends AndroidViewModel {

    private final MutableLiveData<UiState> state = new MutableLiveData<>(UiState.IDLE);

    public MainViewModel(@NonNull Application application){
        super(application);
    }

    public LiveData<UiState> getState(){
        return state;
    }

}
