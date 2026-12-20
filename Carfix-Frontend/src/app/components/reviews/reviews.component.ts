import {AfterViewInit, Component, ElementRef, OnInit, signal, ViewChild} from '@angular/core';
import {AuthenticationService} from '../../services/AuthenticationService/authentication.service';
import {ReviewService} from '../../services/ReviewService/review.service';
import {Review} from '../../model/Review';
import {catchError, of} from 'rxjs';
import {DatePipe, NgClass} from '@angular/common';
import {BarRating, BarRatingEffect} from 'ngx-bar-rating';
import {FormsModule} from '@angular/forms';
import {RouterLink} from '@angular/router';


@Component({
  selector: 'app-reviews',
  standalone: true,
  imports: [
    DatePipe,
    NgClass,
    BarRating,
    BarRatingEffect,
    FormsModule,
    RouterLink
  ],
  templateUrl: './reviews.component.html',
  styleUrl: './reviews.component.css'
})
export class ReviewsComponent implements OnInit{

  //@ViewChild('reviewsContainer') reviewContainer!: ElementRef<HTMLElement>;
  @ViewChild('counter') counter!: ElementRef<HTMLElement>;
  @ViewChild('reviewArea') reviewArea!: ElementRef<HTMLTextAreaElement>;
  reviews = signal<Review[]>([]);
  selectedRating = signal<string>('all');
  selectedSort = signal<string>('newest');
  filteredReviews = signal<Review[]>([]);
  rating: number = -1;
  review: Review  = {id: null, reviewContent: '', rating: -1, reviewDate: new Date(), userDto: null };


  constructor(protected authService: AuthenticationService, private reviewService: ReviewService) {
  }

  ngOnInit() {
    this.reviewService.getReviews().pipe(
      catchError(err => {
        console.error('Не удалось загрзить отзывы', err);
        return of([]);
      })
    ).subscribe(response => {
      this.reviews.set(response.data);
      this.applyFilters();
    })
  }



  applyFilters(): void {
    let filtered = this.reviews();

    if (this.selectedRating() !== 'all') {
      const rating = parseInt(this.selectedRating(), 10);
      filtered = filtered.filter(review => review.rating === rating);
    }

    if (this.selectedSort() === 'newest') {
      filtered = filtered.sort((a, b) => new Date(b.reviewDate).getTime() - new Date(a.reviewDate).getTime());
    } else if (this.selectedSort() === 'oldest') {
      filtered = filtered.sort((a, b) => new Date(a.reviewDate).getTime() - new Date(b.reviewDate).getTime());
    }

    this.filteredReviews.set(filtered);
  }

  updateCounter(){
    const reviewArea = this.reviewArea.nativeElement;
    const counter = this.counter.nativeElement;

    const remaining = 1000 - reviewArea.value.length;

    counter.textContent = `${reviewArea.value.length}/1000`;

    if (remaining < 0) {
      counter.style.color = 'red';
    } else {
      counter.style.color = 'inherit';
    }
  }

  getRatingClass(rating: number): string {
    if (rating >= 4) {
      return 'high-rating'; // Высокий рейтинг
    } else if (rating >= 2 && rating < 4) {
      return 'medium-rating'; // Средний рейтинг
    } else {
      return 'low-rating'; // Низкий рейтинг
    }
  }

  postReview(){
    if(this.rating != -1 && this.review.reviewContent != ''){
      this.review!.rating = this.rating;
      this.reviewService.createReview(this.review!).pipe(
        catchError(err => {
          console.error('Ошибка при создании отзыва',err);
          alert(err.message)
          return of(null);
        })
      ).subscribe(response => {
        console.log('Успешное сохранение отзыва');
        this.reviews.update(reviews => [...reviews, response!.data]);
        this.applyFilters();
      });
    }
    else{
      alert('Заполните отзыв');
    }
  }



}
