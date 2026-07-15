# Design a Social Media Feed System (like Instagram / X / Threads) that allows users to:

* Create posts (text, image, video).<br>
* Follow other users.<br>
* Like and comment on posts.<br>
* View a personalized feed — showing recent posts from followed users.<br>
* Support extensibility (e.g., new post types, ranking algorithms, notifications).<br>


You must use:
OOP concepts (is-a, has-a, composition, abstraction)
Design patterns (Factory, Strategy, Observer)

Entities:
- User
- Post
- Like
- Comment
- Feed
- Notification
- FeedStrategy
- PostFactory

✅ is-a (Inheritance) <br>
TextPost, ImagePost, VideoPost is-a Post <br>
RecentFeedStrategy, PopularFeedStrategy is-a FeedStrategy

✅ has-a (Composition / Aggregation) <br>
User has-a list of Posts <br>
User has-a list of Followers<br> 
Post has-a list of Comments and Likes<br>
Feed has-a FeedStrategy<br>
