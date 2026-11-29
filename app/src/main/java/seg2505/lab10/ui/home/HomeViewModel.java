package seg2505.lab10.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public HomeViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Bienvenue au laboratoire 10 : CI/CD avec CircleCI");
    }

    public LiveData<String> getText() {
        return mText;
    }
}
