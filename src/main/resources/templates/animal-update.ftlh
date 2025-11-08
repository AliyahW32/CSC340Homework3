<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${pageTitle!"Update Animal"}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="/animals">Animal Emporium</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav"
                aria-controls="mainNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="mainNav">
            <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link" href="/animals">Animals</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link active" aria-current="page" href="/animals/update/${animal.animalId}">Update Animal</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/animals/new">Create Animal</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<main class="container py-4">
    <h1 class="h3 mb-4">Update ${animal.name}</h1>

    <#if animal.addedDate??>
        <#assign addedDateValue = animal.addedDate?string["yyyy-MM-dd"]>
    <#else>
        <#assign addedDateValue = "">
    </#if>

    <form class="card shadow-sm p-4 bg-white" action="/animals/update/${animal.animalId}" method="post">
        <input type="hidden" name="animalId" value="${animal.animalId}">
        <div class="mb-3">
            <label class="form-label" for="name">Name</label>
            <input class="form-control" id="name" name="name" type="text" value="${animal.name!""}" required>
        </div>
        <div class="mb-3">
            <label class="form-label" for="type">Species / Type</label>
            <input class="form-control" id="type" name="type" type="text" value="${animal.type!""}" required>
        </div>
        <div class="mb-3">
            <label class="form-label" for="imageUrl">Image URL</label>
            <input class="form-control" id="imageUrl" name="imageUrl" type="url" value="${animal.imageUrl!""}"
                   placeholder="https://example.com/animal.jpg">
        </div>
        <div class="mb-3">
            <label class="form-label" for="age">Age</label>
            <input class="form-control" id="age" name="age" type="number" min="0" value="${animal.age}" required>
        </div>
        <div class="mb-3">
            <label class="form-label" for="addedDate">Added Date</label>
            <input class="form-control" id="addedDate" name="addedDate" type="date" value="${addedDateValue}" required>
        </div>
        <div class="mb-3">
            <label class="form-label" for="description">Description</label>
            <textarea class="form-control" id="description" name="description" rows="4" required>${animal.description!""}</textarea>
        </div>
        <div class="d-flex flex-wrap gap-2">
            <button class="btn btn-primary" type="submit">Save Changes</button>
            <a class="btn btn-outline-secondary" href="/animals/${animal.animalId}">Cancel</a>
        </div>
    </form>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
