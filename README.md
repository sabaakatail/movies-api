## Project Overview
A  REST API for managing a movie database using Spring Boot and JPA.

It basically performs the following functions:
1. Entities to represent movies, genres, and actors
2. CRUD operations for each entity (read, write, update or delete an entity)
3. Endpoints to retrieve movies by genre or release year
4. Functionality to associate actors with movies and vice versa
5. Basic error handling and input validation

## Setup and Installation Instructions
1. Open the cloned directory in your IDE (integrated development environment) like IntelliJ IDEA, Eclipse, or VS Code
2. Navigate to the root directory of the Maven project (where the pom.xml file is located).
3. Run the following maven commands in your terminal: 
> 1. mvn clean install
> 2. mvn spring-boot:run
4. If the build is successful, you can open http://localhost:8080/api/movies in the browser - it should display a list of all movies with associated actors and genres. 
5. If the build is not successful, **~~you are the problem, fix it yourself!~~** Kidding, feel free to reach out to me via discord @saba_aka_tail  
&nbsp;  

  

> ⚠️ The Database is, by default, in-memory only (i.e. no file is created). This can be changed in the application properties. 

## Usage guide
I have added a `Movie Database API.postman_collection.json` file in the kmdb folder. This is collection of requests that you can use to test the API. You can change values/parameters in these requests to test more if needed. 

1. Simply import it into your Postman.  
*There are subfolers for each entity where the relevant CRUD requests are stored. The names of the requests are descriptive, such as "Get movies by genre" etc.*

2. Open a request, and simply click **Send**
3. Check that the **response** alligns with expected behaviour
## Additional Features


I have added some additional validations in entities can further insure that information added to the database is correct. 
For instance:
1. Duration of a movie can't be negative. An error will be shown if negative duration is inserted.
2. A release year of the movie can only be in the past or present year. An error will be shown if a future year is inserted.
3. Similarly Birthday of an actor can't be from future, and a relevant error will be displayed. 
4. Usage of sets for relations instead of lists to enforce uniqueness and reducing the risk of accidental duplication in the database.
5. Genre with the same name can't be added again (Unique constraint is applied)

