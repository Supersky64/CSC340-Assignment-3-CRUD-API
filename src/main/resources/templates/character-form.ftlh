<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>{pageTitle}</title>
    <link rel="stylesheet" href="/style.css">
</head>

<body>

    <nav>
        <a href="/characters">Characters</a>
        <a href="/characters/about">About</a>
        <a href="/characters/new">Add Character</a>
    </nav>

    <div class="content">

        <h1>Add a New Character</h1>

        <form action="/characters" method="post" enctype="multipart/form-data">

            <label>Name:</label>
            <input type="text" name="name" value="${(character.name)!}" placeholder="Character name" required>

            <label>Universe:</label>
            <input type="text" name="universe" value="${(character.universe)!}" placeholder="Universe" required>

            <label>Role:</label>
            <input type="text" name="role" value="${(character.role)!}" placeholder="Hero, Villain, Mage..." required>

            <label>Background:</label>
            <textarea name="background" rows="5">${(character.background)!}</textarea>

            <label>Abilities (comma separated):</label>
            <input type="text" name="abilities" value="${(character.abilities)!}"
                placeholder="Sonic Speed,Homing Attack,Light Speed Dash">

            <label>Personality:</label>
            <textarea name="personality" rows="5">${(character.personality)!}</textarea>

            <label>First Appearance:</label>
            <input type="text" name="firstAppearance" value="${(character.firstAppearance)!}"
                placeholder="Sonic the Hedgehog (1991)">

            <label>Description:</label>
            <textarea name="description" rows="5">${(character.description)!}</textarea>

            <label>Character Image:</label>
            <input type="file" name="imageFile" accept="image/*">



            <button type="submit">
                Add Character
            </button>

        </form>

    </div>

</body>

</html>