package it.unimib.disco.sal.bestmovie.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import it.unimib.disco.sal.bestmovie.models.AllGenreResponse;
import it.unimib.disco.sal.bestmovie.models.Movie;
import it.unimib.disco.sal.bestmovie.models.MovieCreditsResponse;
import it.unimib.disco.sal.bestmovie.models.MovieDescription;
import it.unimib.disco.sal.bestmovie.models.MoviesResponse;
import it.unimib.disco.sal.bestmovie.repositories.MoviesRepository;

public class MovieViewModel extends ViewModel {

    private MutableLiveData<List<Movie>> popularMovies, topRatedMovies, upcomingMovies, nowPlayingMovies;
    private MutableLiveData<MoviesResponse> searchMovieByTitleResponse;
    private MutableLiveData<AllGenreResponse> getAllMovieGenresResponse;
    private MutableLiveData<MoviesResponse> getMoviesSortedByResponse;
    private MutableLiveData<MovieDescription> movieDescriptionResponse;
    private MutableLiveData<MovieCreditsResponse> movieCreditsResponse;

    public MovieViewModel() {
        // Repository is accessed via Singleton instance
    }

    public LiveData<List<Movie>> getPopularMovies() {
        if (popularMovies == null) {
            popularMovies = new MutableLiveData<>();
            MoviesRepository.getInstance().getPopularMovies(popularMovies);
        }
        return popularMovies;
    }

    public LiveData<List<Movie>> getTopRatedMovies() {
        if (topRatedMovies == null) {
            topRatedMovies = new MutableLiveData<>();
            MoviesRepository.getInstance().getTopRatedMovies(topRatedMovies);
        }
        return topRatedMovies;
    }

    public LiveData<List<Movie>> getUpcomingMovies() {
        if (upcomingMovies == null) {
            upcomingMovies = new MutableLiveData<>();
            MoviesRepository.getInstance().getUpcomingMovies(upcomingMovies);
        }
        return upcomingMovies;
    }

    public LiveData<List<Movie>> getNowPlayingMovies() {
        if (nowPlayingMovies == null) {
            nowPlayingMovies = new MutableLiveData<>();
            MoviesRepository.getInstance().getNowPlayingMovies(nowPlayingMovies);
        }
        return nowPlayingMovies;
    }

    public LiveData<MovieDescription> getMovieDescription(int movieID) {
        if (movieDescriptionResponse == null) {
            movieDescriptionResponse = new MutableLiveData<>();
        }
        MoviesRepository.getInstance().getMovieDescription(movieID, movieDescriptionResponse);
        return movieDescriptionResponse;
    }

    public LiveData<MovieCreditsResponse> getMovieCredits(int movieID) {
        if (movieCreditsResponse == null) {
            movieCreditsResponse = new MutableLiveData<>();
        }
        MoviesRepository.getInstance().getMovieCredits(movieID, movieCreditsResponse);
        return movieCreditsResponse;
    }

    public LiveData<MoviesResponse> searchMoviesByTitle(String searchTerm){
        if (searchMovieByTitleResponse == null) {
            searchMovieByTitleResponse = new MutableLiveData<>();
        }
        if(searchTerm != null && !searchTerm.isEmpty()){
            MoviesRepository.getInstance().searchMovieByTitle(searchTerm, searchMovieByTitleResponse);
        }
        return searchMovieByTitleResponse;
    }

    public LiveData<AllGenreResponse> getAllMovieGenres(){
        if (getAllMovieGenresResponse == null) {
            getAllMovieGenresResponse = new MutableLiveData<>();
            MoviesRepository.getInstance().getAllMovieGenres(getAllMovieGenresResponse);
        }
        return getAllMovieGenresResponse;
    }

    public LiveData<MoviesResponse> filterMoviesBy(String filter, String genres){
        if (getMoviesSortedByResponse == null) {
            getMoviesSortedByResponse = new MutableLiveData<>();
        }
        MoviesRepository.getInstance().getMoviesSortedBy(filter, genres, getMoviesSortedByResponse);
        return getMoviesSortedByResponse;
    }

}
