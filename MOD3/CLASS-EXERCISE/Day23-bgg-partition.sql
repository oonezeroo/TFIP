select gid, user, rating,
max(rating) over (partition by gid) as max_rating,
min(rating) over (partition by gid) as min_rating,
rating - lag(rating)  over (partition by gid) as rating_lag
from comment

