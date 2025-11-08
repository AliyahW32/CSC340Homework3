<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${animal.name!"Animal Details"}</title>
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
                    <a class="nav-link" href="/animals/new">Create Animal</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<main class="container py-4">
    <div class="d-flex flex-column flex-md-row justify-content-between gap-3 align-items-start align-items-md-center mb-4">
        <div>
            <h1 class="h3 mb-1">${animal.name!"Animal Details"}</h1>
            <p class="text-muted mb-0">Animal ID: ${animal.animalId}</p>
        </div>
        <div class="d-flex flex-wrap gap-2">
            <a class="btn btn-outline-secondary" href="/animals/update/${animal.animalId}">Edit</a>
            <a class="btn btn-danger" href="/animals/delete/${animal.animalId}"
               onclick="return confirm('Delete ${animal.name}?');">Delete</a>
        </div>
    </div>

    <div class="card shadow-sm">
        <#assign heroImage = animal.imageUrl?has_content?then(animal.imageUrl, "https://placehold.co/1200x400?text=Animal")>
        <img src="${heroImage}" class="card-img-top" alt="${animal.name} photo">
        <div class="card-body">
            <p class="fs-5"><strong>Species:</strong> ${animal.type!"Not specified"}</p>
            <p class="fs-5"><strong>Age:</strong> ${animal.age} year<#if animal.age != 1>s</#if> old</p>
            <p><strong>Description:</strong></p>
            <p class="lead">${animal.description}</p>
            <#if animal.addedDate??>
                <p class="text-muted mb-0">
                    <strong>Added to the emporium:</strong> ${animal.addedDate?string["MMMM d, yyyy"]}
                </p>
            </#if>
        </div>
    </div>

    <div class="mt-4 d-flex flex-wrap gap-2">
        <a class="btn btn-primary" href="/animals">Back to all animals</a>
        <a class="btn btn-outline-primary" href="/animals/new">Create another animal</a>
    </div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
