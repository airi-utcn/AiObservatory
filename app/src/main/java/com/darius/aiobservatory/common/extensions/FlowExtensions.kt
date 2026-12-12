package com.darius.aiobservatory.common.extensions

import com.darius.aiobservatory.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Maps the payload of every [Resource.Success] emission, leaving other states untouched. */
fun <T, R> Flow<Resource<T>>.mapSuccess(transform: (T) -> R): Flow<Resource<R>> = map { resource ->
    when (resource) {
        is Resource.Success -> Resource.Success(transform(resource.data))
        is Resource.Idle -> Resource.Idle
        is Resource.Loading -> Resource.Loading
        is Resource.NoContent -> resource
        is Resource.Error -> resource
    }
}
