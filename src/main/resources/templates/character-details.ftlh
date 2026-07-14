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

    <div class="content">

        <h1>${character.name}</h1>
        <img src="/images/${character.imageUrl}" alt="${character.name}">

        <h2>Background</h2>

        <p>
            ${character.background}
        </p>

        <h2>Abilities</h2>

        <ul>
            <#list character.abilities?split(",") as ability>
                <li>${ability?trim}</li>
            </#list>
        </ul>

        <h2>Personality</h2>

        <p>
            ${character.personality}
        </p>

        <h2>First Appearance</h2>

        <p>
            ${character.firstAppearance}
        </p>

        <a href="/characters/update/${character.id?c}">
            <button>Update Character</button>
        </a>

        <a href="/characters/delete/${character.id?c}">
            <button>Delete Character</button>
        </a>

        <a href="/characters">
            <button>Back to Gallery</button>
        </a>

    </div>

</body>

</html>