<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle}</title>
    <link rel="stylesheet" href="/style.css">
</head>

<body>

    <nav>
        <a href="/characters">Characters</a>
        <a href="/characters/about">About</a>
        <a href="/characters/new">Add Character</a>
    </nav>

    <header>
        <h1>Coolest Characters in all of fiction</h1>
        <p>A gallery of some of the coolest fictional characters in all of media!
            <br>100% objective list!
        </p>
    </header>

    <div class="container">

        <div class="search">
            <form action="/characters/search" method="get">
                <input type="text" name="query" placeholder="Search for Character...">
                <button type="submit">Search</button>
            </form>
        </div>

        <div class="gallery">

            <#list characters as character>

                <div class="card">
                    <img src="/images/${(character.imageUrl)!"sonic_img.jpg"}" alt="Thumbnail of ${character.name}">
                    <h2>${character.name}</h2>
                    <p>Universe: ${character.universe}</p>
                    <p>Role: ${character.role}</p>
                    <p>Description: ${character.description}
                    <a href="/characters/${character.id?c}">View Details</a>
                </div>

            </#list>
        </div>
    </div>

    <footer>
        <p>@ 2026 Bryan Palma</p>
    </footer>
</body>


</html>