<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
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

<h1>Update ${character.name}</h1>

<form action="/characters/update/${character.id?c}" method="post" enctype="multipart/form-data">

    <label>Name:</label>
    <input type="text" name="name" value="${character.name}">

    <label>Universe:</label>
    <input type="text" name="universe" value="${character.universe}">

    <label>Role:</label>
    <input type="text" name="role" value="${character.role}">

    <label>Description:</label>
    <textarea name="description">${character.description}</textarea>

    <label>Background:</label>
    <textarea name="background">${character.background}</textarea>

    <label>Abilities:</label>
    <textarea name="abilities">${character.abilities}</textarea>

    <label>Personality:</label>
    <textarea name="personality">${character.personality}</textarea>

    <label>First Appearance:</label>
    <input type="text" name="firstAppearance" value="${character.firstAppearance}">

    <label>Image:</label>
    <input type="file" name="imageFile">

    <button type="submit">Save Changes</button>

</form>

</div>

</body>
</html>